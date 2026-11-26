
package tn.esprit.nomprenomclasse3.activitemaven.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface IReservationRepository extends JpaRepository<Reservation, Long> {

    // Requête dérivée : trouve les réservations d'un client via son email
    List<Reservation> findByClientEmail(String email);

    // Requête JPQL personnalisée : réservations dont la date de début est après "date"
    @Query("SELECT r FROM Reservation r WHERE r.dateDebut >= :date AND r.statut <> 'ANNULEE'")
    List<Reservation> findReservationsActives(@Param("date") LocalDate date);
}
