package tn.esprit.nomprenomclasse3.activitemaven.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.nomprenomclasse3.activitemaven.dto.VehiculeDTO;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Vehicule;

/**
 * MapStruct génère automatiquement le code de conversion entre Vehicule et VehiculeDTO.
 * componentModel = "spring" signifie que le mapper est un Bean Spring (@Component).
 */
@Mapper(componentModel = "spring")
public interface VehiculeMapper {

    /**
     * Convertit un Vehicule (entité BDD) en VehiculeDTO (objet API).
     * @Mapping dit à MapStruct comment mapper les champs qui ont des noms différents.
     */
    @Mapping(source = "agence.nom", target = "nomAgence")
    VehiculeDTO toDTO(Vehicule vehicule);

    /**
     * Convertit un VehiculeDTO (objet API) en Vehicule (entité BDD).
     * On ignore nomAgence car c'est géré séparément (il faut chercher l'agence par nom).
     */
    @Mapping(target = "agence", ignore = true)
    @Mapping(target = "equipements", ignore = true)
    @Mapping(target = "maintenances", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    Vehicule toEntity(VehiculeDTO dto);
}
