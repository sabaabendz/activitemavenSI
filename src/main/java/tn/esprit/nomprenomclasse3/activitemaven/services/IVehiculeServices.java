package tn.esprit.nomprenomclasse3.activitemaven.services;

import tn.esprit.nomprenomclasse3.activitemaven.entities.CategorieVehicule;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeServices {
    Vehicule getById(Long id);
    Vehicule add(Vehicule entity);
    Vehicule update(Vehicule entity);
    void deleteById(Long id);
    List<Vehicule> findAll();

    // Affecter / désaffecter un véhicule à une agence
    Vehicule assignToAgence(Long idVehicule, Long idAgence);
    Vehicule unassignFromAgence(Long idVehicule);

    // Affecter / désaffecter un équipement à un véhicule
    Vehicule assignEquipement(Long idVehicule, Long idEquipement);
    Vehicule unassignEquipement(Long idVehicule, Long idEquipement);

    // Créer un véhicule et l'affecter directement à une agence
    Vehicule addAndAssignToAgence(Vehicule vehicule, Long idAgence);

    // Filtrer par catégorie
    List<Vehicule> findByCategorie(CategorieVehicule categorie);

    // Filtrer par catégorie ET fourchette de tarif
    List<Vehicule> findByCategorieAndTarif(CategorieVehicule categorie, BigDecimal min, BigDecimal max);
}
