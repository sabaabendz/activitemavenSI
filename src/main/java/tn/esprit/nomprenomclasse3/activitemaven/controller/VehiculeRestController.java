package tn.esprit.nomprenomclasse3.activitemaven.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.nomprenomclasse3.activitemaven.entities.CategorieVehicule;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Vehicule;
import tn.esprit.nomprenomclasse3.activitemaven.services.IVehiculeServices;

import java.math.BigDecimal;
import java.util.List;

@Tag(name = "Gestion des Véhicules", description = "API REST pour la gestion du parc automobile")
@RestController
@RequestMapping("/vehicules")
@RequiredArgsConstructor
public class VehiculeRestController {

    private final IVehiculeServices service;

    @Operation(summary = "Ajouter un véhicule")
    @PostMapping
    public Vehicule create(@RequestBody Vehicule entity) {
        return service.add(entity);
    }

    @Operation(summary = "Récupérer un véhicule par ID")
    @GetMapping("/{id}")
    public Vehicule getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @Operation(summary = "Mettre à jour un véhicule")
    @PutMapping
    public Vehicule update(@RequestBody Vehicule entity) {
        return service.update(entity);
    }

    @Operation(summary = "Supprimer un véhicule par ID")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteById(id);
    }

    @Operation(summary = "Liste de tous les véhicules")
    @GetMapping
    public List<Vehicule> findAll() {
        return service.findAll();
    }

    // ── Affectations ──────────────────────────────────────────────────────────

    @Operation(summary = "Affecter un véhicule à une agence")
    @PutMapping("/{idVehicule}/assign-agence/{idAgence}")
    public Vehicule assignToAgence(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        return service.assignToAgence(idVehicule, idAgence);
    }

    @Operation(summary = "Désaffecter un véhicule de son agence")
    @PutMapping("/{idVehicule}/unassign-agence")
    public Vehicule unassignFromAgence(@PathVariable Long idVehicule) {
        return service.unassignFromAgence(idVehicule);
    }

    @Operation(summary = "Ajouter un équipement à un véhicule")
    @PutMapping("/{idVehicule}/assign-equipement/{idEquipement}")
    public Vehicule assignEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return service.assignEquipement(idVehicule, idEquipement);
    }

    @Operation(summary = "Retirer un équipement d'un véhicule")
    @PutMapping("/{idVehicule}/unassign-equipement/{idEquipement}")
    public Vehicule unassignEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return service.unassignEquipement(idVehicule, idEquipement);
    }

    @Operation(summary = "Créer un véhicule et l'affecter à une agence en une seule requête")
    @PostMapping("/add-assign-agence/{idAgence}")
    public Vehicule addAndAssignToAgence(@RequestBody Vehicule vehicule, @PathVariable Long idAgence) {
        return service.addAndAssignToAgence(vehicule, idAgence);
    }

    // ── Recherches avancées ────────────────────────────────────────────────────

    @Operation(summary = "Filtrer les véhicules par catégorie")
    @GetMapping("/categorie/{categorie}")
    public List<Vehicule> findByCategorie(@PathVariable CategorieVehicule categorie) {
        return service.findByCategorie(categorie);
    }

    @Operation(summary = "Filtrer les véhicules par catégorie et fourchette de tarif")
    @GetMapping("/categorie/{categorie}/tarif/{min}/{max}")
    public List<Vehicule> findByCategorieAndTarif(
            @PathVariable CategorieVehicule categorie,
            @PathVariable BigDecimal min,
            @PathVariable BigDecimal max) {
        return service.findByCategorieAndTarif(categorie, min, max);
    }
}
