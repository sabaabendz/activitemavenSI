package tn.esprit.nomprenomclasse3.activitemaven.dto;

import lombok.Getter;
import lombok.Setter;
import tn.esprit.nomprenomclasse3.activitemaven.entities.StatutReservation;

import java.time.LocalDate;

/**
 * DTO pour la création et la mise à jour d'une Réservation.
 * On envoie seulement les IDs du client et du véhicule, pas les objets entiers.
 */
@Getter
@Setter
public class ReservationDTO {

    private LocalDate dateDebut;
    private LocalDate dateFin;
    private StatutReservation statut;

    // IDs pour les relations (au lieu d'envoyer tout l'objet)
    private Long idClient;
    private Long idVehicule;
}
