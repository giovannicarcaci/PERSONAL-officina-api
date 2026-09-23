package it.carcacigiovanni.officinaapi.controllers;

import it.carcacigiovanni.officinaapi.dto.ClienteDTO;
import it.carcacigiovanni.officinaapi.services.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController //dichiara che la classe è una interfacia di rete e restituisce dati crudi JSON
@RequestMapping("/api/clienti") //assegna l'indirizzo esatto a cui il controller sarà in ascolto
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @GetMapping //associa getClienti() alla richiesta HTTP GET
    public List<ClienteDTO> getClienti() {
        return clienteService.getAllClients();
    }

    @PostMapping
    public ClienteDTO aggiungiCliente(@RequestBody ClienteDTO nuovoCliente) {
        // @RequestBody prende il JSON in arrivo da internet e lo converte automaticamente in ClienteDTO
        return clienteService.salvaCliente(nuovoCliente);
    }
}