# Atelier 8 — Gestion des relations, affectations, désaffectations et cascade

## 1. Tableau des relations traitées

| Relation | Type d'association | Côté propriétaire | `mappedBy` | `CascadeType` | `orphanRemoval` | Stratégie de chargement |
|---|---|---|---|---|---|---|
| `Agence` – `Employe` | `@OneToMany` / `@ManyToOne` | `Employe` (`agence`) | `"agence"` (côté `Agence`) | Aucun | `false` | `LAZY` des deux côtés |
| `Vehicule` – `Equipement` | `@ManyToMany` | `Vehicule` (`equipements`, table `vehicule_equipement`) | `"equipements"` (côté `Equipement`) | Aucun | `false` | `LAZY` des deux côtés |
| `Reservation` – `Contrat` | `@OneToOne` | `Contrat` (`reservation`, colonne `id_reservation`) | `"reservation"` (côté `Reservation`) | `ALL` (côté `Reservation`) | `false` | `LAZY` des deux côtés |
| `Contrat` – `Paiement` | `@OneToMany` / `@ManyToOne` (composition) | `Paiement` (`contrat`) | `"contrat"` (côté `Contrat`) | `ALL` (côté `Contrat`) | `true` | `LAZY` des deux côtés |
| `Agence` – `Vehicule` *(compl.)* | `@OneToMany` / `@ManyToOne` | `Vehicule` (`agence`) | `"agence"` (côté `Agence`) | Aucun | `false` | `LAZY` des deux côtés |
| `Client`, `Vehicule` – `Reservation` *(compl.)* | `@OneToMany` / `@ManyToOne` | `Reservation` (`client`, `vehicule`) | `"client"`, `"vehicule"` | `PERSIST` (côté `Client`) | `false` | `LAZY` des deux côtés |
| `Vehicule` – `Maintenance` *(compl.)* | `@OneToMany` / `@ManyToOne` | `Maintenance` (`vehicule`) | `"vehicule"` (côté `Vehicule`) | `PERSIST` (côté `Vehicule`) | `false` | `LAZY` des deux côtés |

---

## 2. Résultats des 10 scénarios Swagger UI

> Déposer les captures d'écran dans le dossier `docs/swagger/` (ex. `scenario-01.png` ... `scenario-10.png`).

| N° | Scénario | Endpoint testé | Code HTTP attendu | Capture Swagger UI |
|---|---|---|---|---|
| 1 | Affecter un employé à une agence, puis lire l'agence | `POST /api/agences/{agenceId}/employes/{employeId}` puis `GET /api/agences/{id}` | `200 OK` | `docs/swagger/scenario-01.png` |
| 2 | Affecter deux fois le même employé à la même agence | `POST /api/agences/{agenceId}/employes/{employeId}` | `409 Conflict` | `docs/swagger/scenario-02.png` |
| 3 | Désaffecter l'employé, puis lire l'employé | `DELETE /api/agences/{agenceId}/employes/{employeId}` puis `GET /api/employes/{id}` | `200 OK` | `docs/swagger/scenario-03.png` |
| 4 | Affecter puis retirer un équipement à un véhicule | `POST` puis `DELETE /api/vehicules/{id}/equipements/{equipementId}` | `200 OK` | `docs/swagger/scenario-04.png` |
| 5 | Créer un contrat avec 3 paiements en un seul appel | `POST /api/reservations/{id}/contrat` | `201 Created` | `docs/swagger/scenario-05.png` |
| 6 | Retirer un paiement du contrat | `DELETE /api/contrats/{id}/paiements/{paiementId}` | `200 OK` | `docs/swagger/scenario-06.png` |
| 7 | Établir un second contrat pour la même réservation | `POST /api/reservations/{id}/contrat` | `409 Conflict` | `docs/swagger/scenario-07.png` |
| 8 | Supprimer un contrat | `DELETE /api/contrats/{id}` | `204 No Content` | `docs/swagger/scenario-08.png` |
| 9 | Erreur au milieu d'un contrat multi-paiements (ex. paiement avec `montant <= 0`) | `POST /api/reservations/{id}/contrat` | `400 Bad Request` (Rollback) | `docs/swagger/scenario-09.png` |
| 10 | Utiliser un identifiant inexistant | `POST /api/agences/999/employes/1` (ou `GET /api/vehicules/999`) | `404 Not Found` | `docs/swagger/scenario-10.png` |

---

## 3. Requêtes SQL observées et interprétation (Scénarios 4, 5, 6 et 9)

- **Scénario 4 (Affectation puis retrait d'un équipement)** :
  - Lors du `POST`, Hibernate exécute `INSERT INTO vehicule_equipement (vehicule_id_vehicule, equipement_id_equipement) VALUES (?, ?)`.
  - Lors du `DELETE`, Hibernate exécute `DELETE FROM vehicule_equipement WHERE vehicule_id_vehicule = ? AND equipement_id_equipement = ?`.
  - **Interprétation** : Seule la ligne de la table de jointure est ajoutée puis supprimée ; les enregistrements des tables `vehicule` et `equipement` restent intacts.

- **Scénario 5 (Création d'un contrat avec 3 paiements en un appel)** :
  - Hibernate exécute 1 `INSERT INTO contrat (date_signature, montant_total, id_reservation, valide) VALUES (...)` suivi de 3 `INSERT INTO paiement (contrat_id_contrat, date_paiement, mode_paiement, montant) VALUES (...)`.
  - **Interprétation** : Grâce à `CascadeType.ALL` sur `Contrat.paiements` et à la méthode `addPaiement`, la persistance du contrat déclenche automatiquement celle des 3 paiements.

- **Scénario 6 (Retrait d'un paiement du contrat)** :
  - Hibernate exécute `DELETE FROM paiement WHERE id_paiement = ?`.
  - **Interprétation** : Grâce à `orphanRemoval = true`, détacher le paiement de `contrat.getPaiements()` via `removePaiement` entraîne sa suppression physique en base, sans laisser de paiement orphelin.

- **Scénario 9 (Erreur au milieu d'un contrat multi-paiements)** :
  - Hibernate commence l'insertion du contrat et du premier paiement valide dans la transaction, puis l'exception `IllegalArgumentException` est levée sur le paiement invalide (ex. `montant = -10`).
  - **Interprétation** : `@Transactional` déclenche un `ROLLBACK` complet de la transaction : aucune ligne (`contrat` ni `paiement`) n'est validée en base de données (atomicité garantie).

---

## 4. Réponses aux questions de réflexion

1. **Pourquoi synchroniser les deux côtés d'une relation bidirectionnelle ?**  
   Hibernate ne lit que le côté propriétaire (celui qui porte la clé étrangère ou `@JoinTable`) pour générer le SQL, tandis qu'en mémoire Java les deux objets restent désynchronisés si on ne met à jour qu'un seul côté. Synchroniser les deux côtés (`add...` / `remove...`) garantit la cohérence de l'état en mémoire dans la transaction et des réponses JSON avant même le rechargement depuis la base.

2. **Quelle différence entre désaffecter et supprimer ?**  
   **Désaffecter** rompt uniquement le lien entre deux entités (clé étrangère mise à `NULL` ou suppression d'une ligne dans la table de jointure), tout en conservant les deux entités en base. **Supprimer** efface physiquement l'entité de sa table (ce qui arrive dans une composition avec `orphanRemoval = true`, comme `Contrat` – `Paiement`).

3. **Que garantit `@Transactional` sur ces opérations ?**  
   `@Transactional` garantit l'**atomicité** (tout réussit ou tout est annulé via rollback en cas d'exception non contrôlée), l'utilisation d'une **session JPA unique** (évitant `LazyInitializationException` et permettant le *dirty checking* sans appeler `save()` explicitement), et l'optimisation `readOnly = true` pour les lectures.

4. **Quel côté possède la relation `@ManyToMany` et quelle table en résulte ?**  
   Le côté propriétaire est `Vehicule` (attribut `equipements`, portant `@JoinTable`), et `Equipement` est le côté inverse (`mappedBy = "equipements"`). La table de jointure générée en base s'appelle `vehicule_equipement` avec les colonnes `vehicule_id_vehicule` et `equipement_id_equipement`.

---

## 5. Anomalies SonarQube for IDE relevées et corrections

- **Lombok `@Data` évité sur les entités JPA** : utilisation ciblée de `@Getter`, `@Setter`, `@NoArgsConstructor`, `@AllArgsConstructor`, `@Builder`, `@ToString` avec `@ToString.Exclude` sur les associations `LAZY` pour éviter les chargements imprévus et récursions infinies.
- **Injection par constructeur** : utilisation systématique de champs `private final` avec `@RequiredArgsConstructor` (aucune injection par `@Autowired` sur champ).
- **Suppression du code mort et doublons** : suppression des anciennes classes inutilisées (`RestExceptionHandler`, `VehiculeDTO`) et centralisation des exceptions via `GlobalExceptionHandler`, `ResourceNotFoundException` et `BusinessRuleException`.
- **Initialisation des collections avec `@Builder.Default`** : évite les `NullPointerException` lors de l'utilisation du pattern Builder.
