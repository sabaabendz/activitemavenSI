package tn.esprit.nomprenomclasse3.activitemaven.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Employe;
import tn.esprit.nomprenomclasse3.activitemaven.services.IEmployeServices;

import java.util.List;

@Tag(name = "Gestion des Employés", description = "API REST pour la gestion des employés")
@RestController
@RequestMapping("/employes")
@RequiredArgsConstructor
public class EmployeRestController {

    private final IEmployeServices service;

    @Operation(summary = "Créer un employé")
    @PostMapping
    public ResponseEntity<Employe> create(@RequestBody Employe entity) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.add(entity));
    }

    @Operation(summary = "Récupérer un employé par ID")
    @GetMapping("/{id}")
    public Employe getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @Operation(summary = "Mettre à jour un employé")
    @PutMapping
    public Employe update(@RequestBody Employe entity) {
        return service.update(entity);
    }

    @Operation(summary = "Supprimer un employé par ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Lister tous les employés")
    @GetMapping
    public List<Employe> findAll() {
        return service.findAll();
    }
}
