package tn.esprit.nomprenomclasse3.activitemaven.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Reservation;
import tn.esprit.nomprenomclasse3.activitemaven.services.IReservationServices;

import java.time.LocalDate;
import java.util.List;

@Tag(name = "Gestion des Réservations", description = "API REST pour la gestion des réservations de véhicules")
@RestController
@RequestMapping("/reservations")
@RequiredArgsConstructor
public class ReservationRestController {

    private final IReservationServices service;

    @Operation(summary = "Créer une réservation")
    @PostMapping
    public Reservation create(@RequestBody Reservation entity) {
        return service.add(entity);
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
    public void delete(@PathVariable Long id) {
        service.deleteById(id);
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
