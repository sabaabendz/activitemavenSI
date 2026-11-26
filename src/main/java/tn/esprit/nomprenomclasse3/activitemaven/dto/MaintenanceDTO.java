package tn.esprit.nomprenomclasse3.activitemaven.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

/**
 * DTO pour la création et la mise à jour d'une Maintenance.
 */
@Getter
@Setter
public class MaintenanceDTO {

    @NotNull(message = "La date de début est obligatoire")
    private LocalDate dateDebut;

    private LocalDate dateFin;

    @NotBlank(message = "La description est obligatoire")
    private String description;

    // ID du véhicule concerné
    @NotNull(message = "L'id du véhicule est obligatoire")
    private Long idVehicule;
}
