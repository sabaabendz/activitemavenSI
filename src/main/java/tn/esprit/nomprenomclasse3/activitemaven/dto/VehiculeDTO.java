package tn.esprit.nomprenomclasse3.activitemaven.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;
import tn.esprit.nomprenomclasse3.activitemaven.entities.CategorieVehicule;
import tn.esprit.nomprenomclasse3.activitemaven.entities.StatutVehicule;

import java.math.BigDecimal;

/**
 * DTO = Data Transfer Object
 * C'est un objet "simplifié" qu'on envoie/reçoit via l'API.
 * Il ne contient pas les relations JPA complexes — juste les données utiles.
 */
@Getter
@Setter
public class VehiculeDTO {

    @NotBlank(message = "L'immatriculation est obligatoire")
    private String immatriculation;

    @NotBlank(message = "La marque est obligatoire")
    private String marque;

    @NotBlank(message = "Le modèle est obligatoire")
    private String modele;

    @NotNull(message = "La catégorie est obligatoire")
    private CategorieVehicule categorie;

    @NotNull(message = "Le tarif journalier est obligatoire")
    @Positive(message = "Le tarif doit être positif")
    private BigDecimal tarifJournalier;

    private StatutVehicule statut;

    // On n'envoie que le nom de l'agence, pas l'objet Agence complet
    private String nomAgence;
}
