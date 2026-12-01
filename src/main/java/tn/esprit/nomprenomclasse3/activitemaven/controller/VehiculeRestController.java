package tn.esprit.nomprenomclasse3.activitemaven.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.nomprenomclasse3.activitemaven.dto.NbVehiculesAgenceDTO;
import tn.esprit.nomprenomclasse3.activitemaven.dto.VehiculeRequestDTO;
import tn.esprit.nomprenomclasse3.activitemaven.dto.VehiculeResponseDTO;
import tn.esprit.nomprenomclasse3.activitemaven.dto.VehiculeResumeDTO;
import tn.esprit.nomprenomclasse3.activitemaven.entities.CategorieVehicule;
import tn.esprit.nomprenomclasse3.activitemaven.entities.StatutVehicule;
import tn.esprit.nomprenomclasse3.activitemaven.services.IVehiculeServices;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Tag(name = "Gestion des Véhicules", description = "API REST pour la gestion du parc automobile (DTO, Validation, Keywords, Jointures JPQL)")
@RestController
@RequestMapping("/vehicules")
@RequiredArgsConstructor
public class VehiculeRestController {

    private final IVehiculeServices service;

    // ── CRUD DTO ──────────────────────────────────────────────────────────────

    @Operation(summary = "Liste de tous les véhicules (format résumé)")
    @GetMapping
    public List<VehiculeResumeDTO> findAll() {
        return service.findAll();
    }

    @Operation(summary = "Récupérer un véhicule par ID (détails avec agence et équipements)")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Véhicule trouvé"),
            @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    })
    @GetMapping("/{id}")
    public VehiculeResponseDTO findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @Operation(summary = "Créer un nouveau véhicule (données validées)")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Véhicule créé avec statut DISPONIBLE"),
            @ApiResponse(responseCode = "400", description = "Données d'entrée invalides"),
            @ApiResponse(responseCode = "404", description = "Agence introuvable"),
            @ApiResponse(responseCode = "409", description = "Immatriculation déjà existante")
    })
    @PostMapping
    public ResponseEntity<VehiculeResponseDTO> create(@Valid @RequestBody VehiculeRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(dto));
    }

    @Operation(summary = "Mettre à jour un véhicule existant")
    @PutMapping("/{id}")
    public VehiculeResponseDTO update(@PathVariable Long id, @Valid @RequestBody VehiculeRequestDTO dto) {
        return service.update(id, dto);
    }

    @Operation(summary = "Supprimer un véhicule par ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // ── Affectations / Désaffectations (Atelier 8) ────────────────────────────

    @Operation(summary = "Affecter un équipement à un véhicule")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Équipement affecté au véhicule"),
            @ApiResponse(responseCode = "404", description = "Véhicule ou équipement introuvable"),
            @ApiResponse(responseCode = "409", description = "Équipement déjà affecté")
    })
    @PostMapping("/{id}/equipements/{equipementId}")
    public VehiculeResponseDTO affecterEquipement(@PathVariable Long id, @PathVariable Long equipementId) {
        return service.affecterEquipement(id, equipementId);
    }

    @Operation(summary = "Retirer un équipement d'un véhicule")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Équipement retiré du véhicule"),
            @ApiResponse(responseCode = "404", description = "Véhicule ou équipement introuvable"),
            @ApiResponse(responseCode = "409", description = "Lien inexistant")
    })
    @DeleteMapping("/{id}/equipements/{equipementId}")
    public VehiculeResponseDTO desaffecterEquipement(@PathVariable Long id, @PathVariable Long equipementId) {
        return service.desaffecterEquipement(id, equipementId);
    }

    @Operation(summary = "Transférer un véhicule vers une autre agence")
    @PutMapping("/{id}/transfert/{agenceCibleId}")
    public VehiculeResponseDTO transfererVehicule(@PathVariable Long id, @PathVariable Long agenceCibleId) {
        return service.transfererVehicule(id, agenceCibleId);
    }

    // ── Recherches Keywords (Étape 6 : K1 à K10) ──────────────────────────────

    @Operation(summary = "K1 — Rechercher les véhicules d'une marque")
    @GetMapping("/recherche/marque/{marque}")
    public List<VehiculeResumeDTO> findByMarque(@PathVariable String marque) {
        return service.findByMarque(marque);
    }

    @Operation(summary = "K2 — Rechercher par catégorie et statut")
    @GetMapping("/recherche/categorie/{categorie}/statut/{statut}")
    public List<VehiculeResumeDTO> findByCategorieAndStatut(
            @PathVariable CategorieVehicule categorie,
            @PathVariable StatutVehicule statut) {
        return service.findByCategorieAndStatut(categorie, statut);
    }

    @Operation(summary = "K3 — Rechercher par fourchette de tarif, triés par tarif croissant")
    @GetMapping("/recherche/tarif/{min}/{max}")
    public List<VehiculeResumeDTO> findByTarifBetween(
            @PathVariable BigDecimal min,
            @PathVariable BigDecimal max) {
        return service.findByTarifBetween(min, max);
    }

    @Operation(summary = "K4 — Rechercher par mot-clé dans le modèle (insensible à la casse)")
    @GetMapping("/recherche/modele/{motCle}")
    public List<VehiculeResumeDTO> findByModeleContaining(@PathVariable String motCle) {
        return service.findByModeleContaining(motCle);
    }

    @Operation(summary = "K5 — Rechercher par liste de catégories (ex: CITADINE,SUV)")
    @GetMapping("/recherche/categories/{categories}")
    public List<VehiculeResumeDTO> findByCategorieIn(@PathVariable List<CategorieVehicule> categories) {
        return service.findByCategorieIn(categories);
    }

    @Operation(summary = "K6 — Vérifier si une immatriculation existe")
    @GetMapping("/recherche/existe/{immatriculation}")
    public boolean existsByImmatriculation(@PathVariable String immatriculation) {
        return service.existsByImmatriculation(immatriculation);
    }

    @Operation(summary = "K7 — Compter les véhicules selon leur statut")
    @GetMapping("/recherche/count/{statut}")
    public long countByStatut(@PathVariable StatutVehicule statut) {
        return service.countByStatut(statut);
    }

    @Operation(summary = "K8 — Obtenir les 3 véhicules les moins chers")
    @GetMapping("/recherche/moins-chers")
    public List<VehiculeResumeDTO> findTop3MoinsChers() {
        return service.findTop3MoinsChers();
    }

    @Operation(summary = "K9 — Lister les véhicules d'une agence par son ID")
    @GetMapping("/recherche/agence/{agenceId}")
    public List<VehiculeResumeDTO> findByAgenceId(@PathVariable Long agenceId) {
        return service.findByAgenceId(agenceId);
    }

    @Operation(summary = "K10 — Lister les véhicules sans agence")
    @GetMapping("/recherche/sans-agence")
    public List<VehiculeResumeDTO> findSansAgence() {
        return service.findSansAgence();
    }

    // ── Recherches Jointures JPQL (Étape 7 : J1 à J8) ────────────────────────

    @Operation(summary = "J1 — Véhicules des agences d'une ville")
    @GetMapping("/ville/{ville}")
    public List<VehiculeResumeDTO> findByVilleAgence(@PathVariable String ville) {
        return service.findByVilleAgence(ville);
    }

    @Operation(summary = "J2 — Véhicules possédant un équipement donné")
    @GetMapping("/equipement/{libelle}")
    public List<VehiculeResumeDTO> findByEquipement(@PathVariable String libelle) {
        return service.findByEquipement(libelle);
    }

    @Operation(summary = "J3 — Véhicules possédant au moins N équipements")
    @GetMapping("/equipements/min/{n}")
    public List<VehiculeResumeDTO> findAvecAuMoinsNEquipements(@PathVariable long n) {
        return service.findAvecAuMoinsNEquipements(n);
    }

    @Operation(summary = "J4 — Véhicules déjà réservés par un client")
    @GetMapping("/reserves/client/{clientId}")
    public List<VehiculeResumeDTO> findReservesParClient(@PathVariable Long clientId) {
        return service.findReservesParClient(clientId);
    }

    @Operation(summary = "J5 — Véhicules jamais réservés")
    @GetMapping("/jamais-reserves")
    public List<VehiculeResumeDTO> findJamaisReserves() {
        return service.findJamaisReserves();
    }

    @Operation(summary = "J6 — Véhicules en maintenance à une date donnée (YYYY-MM-DD)")
    @GetMapping("/maintenance/{date}")
    public List<VehiculeResumeDTO> findEnMaintenanceLe(@PathVariable LocalDate date) {
        return service.findEnMaintenanceLe(date);
    }

    @Operation(summary = "J8 — Nombre de véhicules par agence")
    @GetMapping("/stats/par-agence")
    public List<NbVehiculesAgenceDTO> compterParAgence() {
        return service.compterParAgence();
    }
}
