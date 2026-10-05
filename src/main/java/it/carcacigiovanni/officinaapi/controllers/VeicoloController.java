package it.carcacigiovanni.officinaapi.controllers;

import it.carcacigiovanni.officinaapi.dto.VehicleDTO;
import it.carcacigiovanni.officinaapi.services.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/veicoli")
public class VeicoloController {

    @Autowired
    private VehicleService vehicleService;

    @GetMapping
    public List<VehicleDTO> getVeicoli() {
        return vehicleService.getTuttiIVeicoli();
    }

    @PostMapping
    public VehicleDTO aggiungiVeicolo(@RequestBody VehicleDTO nuovoVeicolo) {
        return vehicleService.salvaVeicolo(nuovoVeicolo);
    }
}