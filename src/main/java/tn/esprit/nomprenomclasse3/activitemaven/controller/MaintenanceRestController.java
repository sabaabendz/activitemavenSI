package tn.esprit.nomprenomclasse3.activitemaven.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Maintenance;
import tn.esprit.nomprenomclasse3.activitemaven.services.IMaintenanceServices;

import java.util.List;

@Tag(name = "Gestion des Maintenances", description = "API REST pour la gestion des maintenances des véhicules")
@RestController
@RequestMapping("/maintenances")
@RequiredArgsConstructor
public class MaintenanceRestController {

    private final IMaintenanceServices service;

    @Operation(summary = "Ajouter une maintenance")
    @PostMapping
    public ResponseEntity<Maintenance> create(@RequestBody Maintenance entity) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.add(entity));
    }

    @Operation(summary = "Planifier une maintenance pour un véhicule")
    @PostMapping("/vehicules/{vehiculeId}")
    public ResponseEntity<Maintenance> planifierMaintenance(
            @PathVariable Long vehiculeId,
            @RequestBody Maintenance maintenance) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.planifierMaintenance(vehiculeId, maintenance));
    }

    @Operation(summary = "Récupérer une maintenance par ID")
    @GetMapping("/{id}")
    public Maintenance getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @Operation(summary = "Mettre à jour une maintenance")
    @PutMapping
    public Maintenance update(@RequestBody Maintenance entity) {
        return service.update(entity);
    }

    @Operation(summary = "Supprimer une maintenance par ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Lister toutes les maintenances")
    @GetMapping
    public List<Maintenance> findAll() {
        return service.findAll();
    }
}
