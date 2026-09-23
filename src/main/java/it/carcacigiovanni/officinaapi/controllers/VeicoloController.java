package it.carcacigiovanni.officinaapi.controllers;

import it.carcacigiovanni.officinaapi.dto.VeicoloDTO;
import it.carcacigiovanni.officinaapi.services.VeicoloService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/veicoli")
public class VeicoloController {

    @Autowired
    private VeicoloService veicoloService;

    @GetMapping
    public List<VeicoloDTO> getVeicoli() {
        return veicoloService.getTuttiIVeicoli();
    }

    @PostMapping
    public VeicoloDTO aggiungiVeicolo(@RequestBody VeicoloDTO nuovoVeicolo) {
        return veicoloService.salvaVeicolo(nuovoVeicolo);
    }
}