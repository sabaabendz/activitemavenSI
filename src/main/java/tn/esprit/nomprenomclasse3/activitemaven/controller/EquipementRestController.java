package tn.esprit.nomprenomclasse3.activitemaven.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Equipement;
import tn.esprit.nomprenomclasse3.activitemaven.services.IEquipementServices;

import java.util.List;

@Tag(name = "Gestion des Équipements", description = "API REST pour la gestion des équipements")
@RestController
@RequestMapping("/equipements")
@RequiredArgsConstructor
public class EquipementRestController {

    private final IEquipementServices service;

    @Operation(summary = "Créer un équipement")
    @PostMapping
    public ResponseEntity<Equipement> create(@RequestBody Equipement entity) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.add(entity));
    }

    @Operation(summary = "Récupérer un équipement par ID")
    @GetMapping("/{id}")
    public Equipement getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @Operation(summary = "Mettre à jour un équipement")
    @PutMapping
    public Equipement update(@RequestBody Equipement entity) {
        return service.update(entity);
    }

    @Operation(summary = "Supprimer un équipement par ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Lister tous les équipements")
    @GetMapping
    public List<Equipement> findAll() {
        return service.findAll();
    }
}
