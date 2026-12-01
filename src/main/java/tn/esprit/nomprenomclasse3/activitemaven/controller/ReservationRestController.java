package tn.esprit.nomprenomclasse3.activitemaven.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Contrat;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Reservation;
import tn.esprit.nomprenomclasse3.activitemaven.services.IContratServices;
import tn.esprit.nomprenomclasse3.activitemaven.services.IReservationServices;

import java.time.LocalDate;
import java.util.List;

@Tag(name = "Gestion des Réservations", description = "API REST pour la gestion des réservations de véhicules")
@RestController
@RequestMapping("/reservations")
@RequiredArgsConstructor
public class ReservationRestController {

    private final IReservationServices service;
    private final IContratServices contratServices;

    @Operation(summary = "Créer une réservation")
    @PostMapping
    public ResponseEntity<Reservation> create(@RequestBody Reservation entity) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.add(entity));
    }

    @Operation(summary = "Créer une réservation pour un client et un véhicule donnés")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Réservation créée"),
            @ApiResponse(responseCode = "404", description = "Client ou véhicule introuvable")
    })
    @PostMapping("/clients/{clientId}/vehicules/{vehiculeId}")
    public ResponseEntity<Reservation> creerReservation(
            @PathVariable Long clientId,
            @PathVariable Long vehiculeId,
            @RequestBody Reservation reservation) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.creerReservation(clientId, vehiculeId, reservation));
    }

    @Operation(summary = "Établir le contrat (avec ses paiements éventuels) d'une réservation")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Contrat créé avec ses paiements"),
            @ApiResponse(responseCode = "400", description = "Paiement invalide (rollback complet)"),
            @ApiResponse(responseCode = "404", description = "Réservation introuvable"),
            @ApiResponse(responseCode = "409", description = "La réservation possède déjà un contrat")
    })
    @PostMapping("/{id}/contrat")
    public ResponseEntity<Contrat> creerContrat(@PathVariable Long id, @RequestBody Contrat contrat) {
        return ResponseEntity.status(HttpStatus.CREATED).body(contratServices.creerContrat(id, contrat));
    }

    @Operation(summary = "Récupérer une réservation par ID")
    @GetMapping("/{id}")
    public Reservation getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @Operation(summary = "Mettre à jour une réservation")
    @PutMapping
    public Reservation update(@RequestBody Reservation entity) {
        return service.update(entity);
    }

    @Operation(summary = "Supprimer une réservation par ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Liste de toutes les réservations")
    @GetMapping
    public List<Reservation> findAll() {
        return service.findAll();
    }

    @Operation(summary = "Trouver les réservations d'un client par email")
    @GetMapping("/client/{email}")
    public List<Reservation> findByClientEmail(@PathVariable String email) {
        return service.findByClientEmail(email);
    }

    @Operation(summary = "Trouver les réservations actives à partir d'une date (format: YYYY-MM-DD)")
    @GetMapping("/actives/{date}")
    public List<Reservation> findReservationsActives(@PathVariable LocalDate date) {
        return service.findReservationsActives(date);
    }
}
