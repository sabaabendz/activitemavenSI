package tn.esprit.nomprenomclasse3.activitemaven.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.nomprenomclasse3.activitemaven.dto.MaintenanceDTO;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Maintenance;

/**
 * MapStruct génère automatiquement le code de conversion entre Maintenance et MaintenanceDTO.
 */
@Mapper(componentModel = "spring")
public interface MaintenanceMapper {

    @Mapping(source = "vehicule.idVehicule", target = "idVehicule")
    MaintenanceDTO toDTO(Maintenance maintenance);

    @Mapping(target = "idMaintenance", ignore = true)
    @Mapping(target = "vehicule", ignore = true)
    Maintenance toEntity(MaintenanceDTO dto);
}
