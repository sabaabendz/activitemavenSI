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
import tn.esprit.nomprenomclasse3.activitemaven.entities.Paiement;
import tn.esprit.nomprenomclasse3.activitemaven.services.IContratServices;

import java.util.List;

@Tag(name = "Gestion des Contrats", description = "API REST pour la gestion des contrats et de leurs paiements")
@RestController
@RequestMapping("/contrats")
@RequiredArgsConstructor
public class ContratRestController {

    private final IContratServices service;

    @Operation(summary = "Récupérer un contrat par ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Contrat trouvé"),
            @ApiResponse(responseCode = "404", description = "Contrat introuvable")
    })
    @GetMapping("/{id}")
    public Contrat getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @Operation(summary = "Mettre à jour un contrat")
    @PutMapping
    public Contrat update(@RequestBody Contrat entity) {
        return service.update(entity);
    }

    @Operation(summary = "Supprimer un contrat (supprime ses paiements en cascade)")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Contrat et paiements supprimés"),
            @ApiResponse(responseCode = "404", description = "Contrat introuvable")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Lister tous les contrats")
    @GetMapping
    public List<Contrat> findAll() {
        return service.findAll();
    }

    @Operation(summary = "Ajouter un paiement à un contrat")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Paiement ajouté au contrat"),
            @ApiResponse(responseCode = "400", description = "Montant invalide"),
            @ApiResponse(responseCode = "404", description = "Contrat introuvable")
    })
    @PostMapping("/{id}/paiements")
    public ResponseEntity<Contrat> ajouterPaiement(@PathVariable Long id, @RequestBody Paiement paiement) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.ajouterPaiement(id, paiement));
    }

    @Operation(summary = "Retirer (supprimer) un paiement d'un contrat")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Paiement retiré et supprimé (orphanRemoval)"),
            @ApiResponse(responseCode = "404", description = "Contrat ou paiement introuvable"),
            @ApiResponse(responseCode = "409", description = "Le paiement n'appartient pas à ce contrat")
    })
    @DeleteMapping("/{id}/paiements/{paiementId}")
    public Contrat retirerPaiement(@PathVariable Long id, @PathVariable Long paiementId) {
        return service.retirerPaiement(id, paiementId);
    }
}
