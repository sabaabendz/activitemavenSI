package tn.esprit.nomprenomclasse3.activitemaven.services;

import tn.esprit.nomprenomclasse3.activitemaven.entities.Contrat;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Paiement;

import java.util.List;

public interface IContratServices {
    Contrat getById(Long id);
    Contrat add(Contrat entity);
    Contrat update(Contrat entity);
    void deleteById(Long id);
    List<Contrat> findAll();

    // Atelier 8 : Contrat - Reservation (@OneToOne) et Contrat - Paiement (composition)
    Contrat creerContrat(Long reservationId, Contrat contrat);
    Contrat ajouterPaiement(Long contratId, Paiement paiement);
    Contrat retirerPaiement(Long contratId, Long paiementId);
}
