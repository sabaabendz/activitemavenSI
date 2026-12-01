package tn.esprit.nomprenomclasse3.activitemaven.services.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Contrat;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Paiement;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Reservation;
import tn.esprit.nomprenomclasse3.activitemaven.exception.BusinessRuleException;
import tn.esprit.nomprenomclasse3.activitemaven.exception.ResourceNotFoundException;
import tn.esprit.nomprenomclasse3.activitemaven.repository.IContratRepository;
import tn.esprit.nomprenomclasse3.activitemaven.repository.IPaiementRepository;
import tn.esprit.nomprenomclasse3.activitemaven.repository.IReservationRepository;
import tn.esprit.nomprenomclasse3.activitemaven.services.IContratServices;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ContratServiceImpl implements IContratServices {

    private final IContratRepository contratRepository;
    private final IReservationRepository reservationRepository;
    private final IPaiementRepository paiementRepository;

    @Override
    @Transactional(readOnly = true)
    public Contrat getById(Long id) {
        return contratRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contrat", id));
    }

    @Override
    @Transactional
    public Contrat add(Contrat entity) {
        return contratRepository.save(entity);
    }

    @Override
    @Transactional
    public Contrat update(Contrat entity) {
        if (entity.getIdContrat() == null) {
            throw new IllegalArgumentException("Un id est requis pour mettre à jour un Contrat.");
        }
        if (!contratRepository.existsById(entity.getIdContrat())) {
            throw new ResourceNotFoundException("Contrat", entity.getIdContrat());
        }
        return contratRepository.save(entity);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        Contrat contrat = contratRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contrat", id));
        if (contrat.getReservation() != null) {
            contrat.getReservation().retirerContrat();
        }
        contratRepository.delete(contrat);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Contrat> findAll() {
        return contratRepository.findAll();
    }

    @Override
    @Transactional
    public Contrat creerContrat(Long reservationId, Contrat contrat) {
        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation", reservationId));

        if (reservation.getContrat() != null) {
            throw new BusinessRuleException("La réservation " + reservationId + " possède déjà un contrat.");
        }

        List<Paiement> paiementsInitiaux = contrat.getPaiements() != null
                ? new ArrayList<>(contrat.getPaiements())
                : List.of();
        if (contrat.getPaiements() != null) {
            contrat.getPaiements().clear();
        } else {
            contrat.setPaiements(new ArrayList<>());
        }

        reservation.assignerContrat(contrat);
        Contrat savedContrat = contratRepository.saveAndFlush(contrat);

        for (Paiement paiement : paiementsInitiaux) {
            validerPaiement(paiement);
            savedContrat.addPaiement(paiement);
            contratRepository.saveAndFlush(savedContrat);
        }

        return savedContrat;
    }

    @Override
    @Transactional
    public Contrat ajouterPaiement(Long contratId, Paiement paiement) {
        Contrat contrat = contratRepository.findById(contratId)
                .orElseThrow(() -> new ResourceNotFoundException("Contrat", contratId));
        validerPaiement(paiement);
        contrat.addPaiement(paiement);
        return contratRepository.save(contrat);
    }

    @Override
    @Transactional
    public Contrat retirerPaiement(Long contratId, Long paiementId) {
        Contrat contrat = contratRepository.findById(contratId)
                .orElseThrow(() -> new ResourceNotFoundException("Contrat", contratId));
        Paiement paiement = paiementRepository.findById(paiementId)
                .orElseThrow(() -> new ResourceNotFoundException("Paiement", paiementId));

        if (paiement.getContrat() == null || !paiement.getContrat().getIdContrat().equals(contratId)) {
            throw new BusinessRuleException("Le paiement " + paiementId + " n'appartient pas au contrat " + contratId + ".");
        }

        contrat.removePaiement(paiement);
        return contratRepository.save(contrat);
    }

    private void validerPaiement(Paiement paiement) {
        if (paiement.getMontant() == null || paiement.getMontant().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Le montant du paiement doit être strictement positif.");
        }
    }
}
