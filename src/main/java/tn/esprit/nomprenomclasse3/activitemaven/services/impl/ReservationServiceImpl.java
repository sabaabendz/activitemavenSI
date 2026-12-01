package tn.esprit.nomprenomclasse3.activitemaven.services.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Client;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Reservation;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Vehicule;
import tn.esprit.nomprenomclasse3.activitemaven.exception.ResourceNotFoundException;
import tn.esprit.nomprenomclasse3.activitemaven.repository.IClientRepository;
import tn.esprit.nomprenomclasse3.activitemaven.repository.IReservationRepository;
import tn.esprit.nomprenomclasse3.activitemaven.repository.IVehiculeRepository;
import tn.esprit.nomprenomclasse3.activitemaven.services.IReservationServices;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationServiceImpl implements IReservationServices {

    private final IReservationRepository reservationRepository;
    private final IClientRepository clientRepository;
    private final IVehiculeRepository vehiculeRepository;

    @Override
    @Transactional(readOnly = true)
    public Reservation getById(Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation", id));
    }

    @Override
    @Transactional
    public Reservation add(Reservation entity) {
        return reservationRepository.save(entity);
    }

    @Override
    @Transactional
    public Reservation update(Reservation entity) {
        if (entity.getIdReservation() == null) {
            throw new IllegalArgumentException("Un id est requis pour mettre à jour une Reservation.");
        }
        if (!reservationRepository.existsById(entity.getIdReservation())) {
            throw new ResourceNotFoundException("Reservation", entity.getIdReservation());
        }
        return reservationRepository.save(entity);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        if (!reservationRepository.existsById(id)) {
            throw new ResourceNotFoundException("Reservation", id);
        }
        reservationRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Reservation> findAll() {
        return reservationRepository.findAll();
    }

    @Override
    @Transactional
    public Reservation creerReservation(Long clientId, Long vehiculeId, Reservation reservation) {
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new ResourceNotFoundException("Client", clientId));
        Vehicule vehicule = vehiculeRepository.findById(vehiculeId)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule", vehiculeId));

        client.addReservation(reservation);
        vehicule.addReservation(reservation);
        return reservationRepository.save(reservation);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Reservation> findByClientEmail(String email) {
        return reservationRepository.findByClientEmail(email);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Reservation> findReservationsActives(LocalDate date) {
        return reservationRepository.findReservationsActives(date);
    }
}
