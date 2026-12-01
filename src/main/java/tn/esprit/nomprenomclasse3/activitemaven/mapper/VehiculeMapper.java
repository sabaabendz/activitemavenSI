package tn.esprit.nomprenomclasse3.activitemaven.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.nomprenomclasse3.activitemaven.dto.VehiculeRequestDTO;
import tn.esprit.nomprenomclasse3.activitemaven.dto.VehiculeResponseDTO;
import tn.esprit.nomprenomclasse3.activitemaven.dto.VehiculeResumeDTO;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Equipement;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Vehicule;

import java.util.List;

@Mapper(componentModel = "spring")
public interface VehiculeMapper {

    // 1. Entité -> DTO détaillé
    @Mapping(source = "idVehicule", target = "id")
    @Mapping(source = "agence.nom", target = "nomAgence")
    @Mapping(source = "equipements", target = "equipements")
    VehiculeResponseDTO toDto(Vehicule vehicule);

    // 2. Entité -> DTO résumé
    @Mapping(source = "idVehicule", target = "id")
    VehiculeResumeDTO toResumeDto(Vehicule vehicule);

    List<VehiculeResumeDTO> toResumeDtoList(List<Vehicule> vehicules);

    // 3. DTO -> Entité
    @Mapping(target = "idVehicule", ignore = true)
    @Mapping(target = "statut", constant = "DISPONIBLE")
    @Mapping(target = "agence", ignore = true)
    @Mapping(target = "equipements", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    @Mapping(target = "maintenances", ignore = true)
    Vehicule toEntity(VehiculeRequestDTO dto);

    // 4. Conversion d'un élément de la collection d'équipements
    default String toLibelle(Equipement equipement) {
        return equipement != null ? equipement.getLibelle() : null;
    }
}
