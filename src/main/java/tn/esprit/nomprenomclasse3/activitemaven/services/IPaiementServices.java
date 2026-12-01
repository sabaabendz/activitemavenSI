package tn.esprit.nomprenomclasse3.activitemaven.services;

import tn.esprit.nomprenomclasse3.activitemaven.entities.Paiement;

import java.util.List;

/**
 * Atelier 8 : IPaiementService reste en lecture seule.
 * Un paiement ne se crée et ne se retire qu'à travers son contrat.
 */
public interface IPaiementServices {
    Paiement getById(Long id);
    List<Paiement> findAll();
}
