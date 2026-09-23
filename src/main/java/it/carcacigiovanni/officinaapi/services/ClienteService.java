package it.carcacigiovanni.officinaapi.services;

import it.carcacigiovanni.officinaapi.dto.ClienteDTO;
import it.carcacigiovanni.officinaapi.entities.Cliente;
import it.carcacigiovanni.officinaapi.repositories.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ClienteService{

    @Autowired //inietta la repo senza dover chiamare new ClienteRepository
    private ClienteRepository clienteRepo;

    public List<ClienteDTO> getAllClients(){

        List<Cliente> grezzi = clienteRepo.findAll(); //prendiamo i blocchi grezzi dal db

        List<ClienteDTO> ready= new ArrayList<>(); //scatola vuota per i pacchetti da spedire

        //travaso pezzo per pezzo
        for(Cliente c: grezzi){
            ClienteDTO dto= new ClienteDTO();
            dto.setIdCliente(c.getIdCliente());
            dto.setNome(c.getNome());
            dto.setCognome(c.getCognome());
            dto.setEmail(c.getEmail());
            dto.setTelefono(c.getTelefono());

            ready.add(dto);
        }
        return ready;
    }

    // Travaso inverso: dal Web (DTO) al Database (Entity)
    public ClienteDTO salvaCliente(ClienteDTO dto) {
        Cliente entity = new Cliente();
        entity.setNome(dto.getNome());
        entity.setCognome(dto.getCognome());
        entity.setEmail(dto.getEmail());
        entity.setTelefono(dto.getTelefono());

        // Il magazziniere salva fisicamente nel DB e ci restituisce l'oggetto con l'ID auto-generato
        Cliente salvato = clienteRepo.save(entity);

        // Aggiorniamo il DTO con l'ID appena creato e lo restituiamo come ricevuta
        dto.setIdCliente(salvato.getIdCliente());
        return dto;
    }
}