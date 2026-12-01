package tn.esprit.nomprenomclasse3.activitemaven.dto;

import tn.esprit.nomprenomclasse3.activitemaven.entities.CategorieVehicule;
import tn.esprit.nomprenomclasse3.activitemaven.entities.StatutVehicule;

import java.math.BigDecimal;
import java.util.List;

public record VehiculeResponseDTO(
        Long id,
        String immatriculation,
        String marque,
        String modele,
        CategorieVehicule categorie,
        BigDecimal tarifJournalier,
        StatutVehicule statut,
        String nomAgence,
        List<String> equipements
) {
}
