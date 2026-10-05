package it.carcacigiovanni.officinaapi.services;

import it.carcacigiovanni.officinaapi.dto.ClientDTO;
import it.carcacigiovanni.officinaapi.entities.Client;
import it.carcacigiovanni.officinaapi.mappers.ClientMapper;
import it.carcacigiovanni.officinaapi.repositories.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService{

    @Autowired //inietta la repo senza dover chiamare new ClienteRepository
    private ClientRepository clienteRepo;

    @Autowired
    private ClientMapper clientMapper;

    public List<ClientDTO> getAllClients(){
        return clienteRepo.findAll()
                .stream()
                .map(clientMapper::toDTO)
                .toList();
    }

    // Travaso inverso: dal Web (DTO) al Database (Entity)
    public ClientDTO salvaCliente(ClientDTO dto) {
        Client entity= clientMapper.toEntity(dto);

        Client saved= clienteRepo.save(entity);

        return clientMapper.toDTO(saved);
    }

    public ClientDTO updateClient(Integer id, ClientDTO dtoUpdate){
        Client entity= clienteRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Client not found"));

        entity.setName(dtoUpdate.getNome());
        entity.setSurname(dtoUpdate.getCognome());
        entity.setEmail(dtoUpdate.getEmail());
        entity.setPhone(dtoUpdate.getTelefono());
        clienteRepo.save(entity);
        dtoUpdate.setIdCliente(id);
        return dtoUpdate;
    }

    public void removeClient(Integer id){
        if(!clienteRepo.existsById(id)) throw new RuntimeException("Client not found");
        clienteRepo.deleteById(id);
    }
}
