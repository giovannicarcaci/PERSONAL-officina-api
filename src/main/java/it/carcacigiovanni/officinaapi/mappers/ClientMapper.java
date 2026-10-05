package it.carcacigiovanni.officinaapi.mappers;

import it.carcacigiovanni.officinaapi.dto.ClientDTO;
import it.carcacigiovanni.officinaapi.entities.Client;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ClientMapper {

    // Da Entity a DTO
    ClientDTO toDTO(Client entity);

    // Da DTO a Entity
    Client toEntity(ClientDTO dto);
}