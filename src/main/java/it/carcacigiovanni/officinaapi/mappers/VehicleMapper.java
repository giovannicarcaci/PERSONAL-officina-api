package it.carcacigiovanni.officinaapi.mappers;

import it.carcacigiovanni.officinaapi.dto.VehicleDTO;
import it.carcacigiovanni.officinaapi.entities.Vehicle;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface VehicleMapper {
    VehicleDTO toDTO(Vehicle entity);
    Vehicle toEntity(VehicleDTO dto);
}