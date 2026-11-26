package tn.esprit.nomprenomclasse3.activitemaven.services;

import tn.esprit.nomprenomclasse3.activitemaven.entities.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface IReservationServices {
    Reservation getById(Long id);
    Reservation add(Reservation entity);
    Reservation update(Reservation entity);
    void deleteById(Long id);
    List<Reservation> findAll();

    // Trouver les réservations d'un client par email
    List<Reservation> findByClientEmail(String email);

    // Trouver les réservations actives à une date donnée
    List<Reservation> findReservationsActives(LocalDate date);
}
