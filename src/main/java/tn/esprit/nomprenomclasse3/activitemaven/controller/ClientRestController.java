package tn.esprit.nomprenomclasse3.activitemaven.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Client;
import tn.esprit.nomprenomclasse3.activitemaven.services.IClientServices;

import java.util.List;

@Tag(name = "Gestion des Clients", description = "API REST pour la gestion des clients")
@RestController
@RequestMapping("/clients")
@RequiredArgsConstructor
public class ClientRestController {

    private final IClientServices service;

    @Operation(summary = "Créer un client")
    @PostMapping
    public ResponseEntity<Client> create(@RequestBody Client entity) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.add(entity));
    }

    @Operation(summary = "Récupérer un client par ID")
    @GetMapping("/{id}")
    public Client getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @Operation(summary = "Mettre à jour un client")
    @PutMapping
    public Client update(@RequestBody Client entity) {
        return service.update(entity);
    }

    @Operation(summary = "Supprimer un client par ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Lister tous les clients")
    @GetMapping
    public List<Client> findAll() {
        return service.findAll();
    }
}
