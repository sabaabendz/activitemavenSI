package tn.esprit.nomprenomclasse3.activitemaven.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Agence;
import tn.esprit.nomprenomclasse3.activitemaven.services.IAgenceServices;

import java.util.List;

@Tag(name = "Gestion des Agences", description = "API REST pour la gestion des agences et de leurs affectations")
@RestController
@RequestMapping("/agences")
@RequiredArgsConstructor
public class AgenceRestController {

    private final IAgenceServices service;

    @Operation(summary = "Créer une agence")
    @ApiResponse(responseCode = "201", description = "Agence créée")
    @PostMapping
    public ResponseEntity<Agence> create(@RequestBody Agence entity) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.add(entity));
    }

    @Operation(summary = "Récupérer une agence par ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Agence trouvée"),
            @ApiResponse(responseCode = "404", description = "Agence introuvable")
    })
    @GetMapping("/{id}")
    public Agence getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @Operation(summary = "Mettre à jour une agence")
    @PutMapping
    public Agence update(@RequestBody Agence entity) {
        return service.update(entity);
    }

    @Operation(summary = "Supprimer une agence par ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Lister toutes les agences")
    @GetMapping
    public List<Agence> findAll() {
        return service.findAll();
    }

    @Operation(summary = "Affecter un employé à une agence")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Employé affecté à l'agence"),
            @ApiResponse(responseCode = "404", description = "Agence ou employé introuvable"),
            @ApiResponse(responseCode = "409", description = "Employé déjà affecté à cette agence")
    })
    @PostMapping("/{agenceId}/employes/{employeId}")
    public Agence affecterEmploye(@PathVariable Long agenceId, @PathVariable Long employeId) {
        return service.affecterEmploye(agenceId, employeId);
    }

    @Operation(summary = "Désaffecter un employé d'une agence")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Employé désaffecté de l'agence"),
            @ApiResponse(responseCode = "404", description = "Agence ou employé introuvable"),
            @ApiResponse(responseCode = "409", description = "Lien inexistant entre l'agence et l'employé")
    })
    @DeleteMapping("/{agenceId}/employes/{employeId}")
    public Agence desaffecterEmploye(@PathVariable Long agenceId, @PathVariable Long employeId) {
        return service.desaffecterEmploye(agenceId, employeId);
    }

    @Operation(summary = "Affecter un véhicule à une agence")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Véhicule affecté à l'agence"),
            @ApiResponse(responseCode = "404", description = "Agence ou véhicule introuvable"),
            @ApiResponse(responseCode = "409", description = "Véhicule déjà affecté à cette agence")
    })
    @PostMapping("/{agenceId}/vehicules/{vehiculeId}")
    public Agence affecterVehicule(@PathVariable Long agenceId, @PathVariable Long vehiculeId) {
        return service.affecterVehicule(agenceId, vehiculeId);
    }

    @Operation(summary = "Désaffecter un véhicule d'une agence")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Véhicule désaffecté de l'agence"),
            @ApiResponse(responseCode = "404", description = "Agence ou véhicule introuvable"),
            @ApiResponse(responseCode = "409", description = "Lien inexistant entre l'agence et le véhicule")
    })
    @DeleteMapping("/{agenceId}/vehicules/{vehiculeId}")
    public Agence desaffecterVehicule(@PathVariable Long agenceId, @PathVariable Long vehiculeId) {
        return service.desaffecterVehicule(agenceId, vehiculeId);
    }
}
