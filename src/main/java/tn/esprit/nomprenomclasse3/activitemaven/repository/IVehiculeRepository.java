
package tn.esprit.nomprenomclasse3.activitemaven.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.nomprenomclasse3.activitemaven.entities.CategorieVehicule;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {

    // Requête dérivée : Spring génère automatiquement le SQL
    List<Vehicule> findByCategorie(CategorieVehicule categorie);

    // Requête dérivée avec fourchette de prix
    List<Vehicule> findByCategorieAndTarifJournalierBetween(
            CategorieVehicule categorie,
            BigDecimal min,
            BigDecimal max
    );
}
