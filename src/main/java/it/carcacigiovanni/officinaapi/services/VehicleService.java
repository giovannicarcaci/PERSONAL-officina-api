package it.carcacigiovanni.officinaapi.services;

import it.carcacigiovanni.officinaapi.dto.VehicleDTO;
import it.carcacigiovanni.officinaapi.entities.Vehicle;
import it.carcacigiovanni.officinaapi.mappers.VehicleMapper;
import it.carcacigiovanni.officinaapi.repositories.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleService {

    @Autowired
    private VehicleRepository vehicleRepository;

    @Autowired
    private VehicleMapper vehicleMapper;

    // GET: Ottieni tutti i veicoli
    public List<VehicleDTO> getAllVehicles() {
        return vehicleRepository.findAll()
                .stream()
                .map(vehicleMapper::toDTO)
                .toList();
    }

    // GET: Ottieni un veicolo specifico tramite ID
    public VehicleDTO getVehicleById(Integer id) {
        Vehicle entity = vehicleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vehicle not found with id: " + id));
        return vehicleMapper.toDTO(entity);
    }

    // POST: Crea un nuovo veicolo
    public VehicleDTO createVehicle(VehicleDTO newVehicle) {
        Vehicle entity = vehicleMapper.toEntity(newVehicle);
        Vehicle saved = vehicleRepository.save(entity);
        return vehicleMapper.toDTO(saved);
    }

    // PUT: Aggiorna un veicolo esistente
    public VehicleDTO updateVehicle(Integer id, VehicleDTO vehicleUpdate) {
        Vehicle entity = vehicleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vehicle not found with id: " + id));

        // Aggiorna solo i campi necessari. L'ID non si tocca mai.
        entity.setBrand(vehicleUpdate.getBrand()); // Sostituisci con i nomi esatti dei tuoi campi in inglese (es. marca -> brand)
        entity.setModel(vehicleUpdate.getModel());
        entity.setLicensePlate(vehicleUpdate.getLicensePlate());
        entity.setRegistrationYear(vehicleUpdate.getRegistrationYear());

        // Se gestisci l'ID del cliente proprietario direttamente qui:
        // entity.setClientId(vehicleUpdate.getClientId());

        Vehicle saved = vehicleRepository.save(entity);
        return vehicleMapper.toDTO(saved);
    }

    // DELETE: Elimina un veicolo
    public void deleteVehicle(Integer id) {
        if (!vehicleRepository.existsById(id)) {
            throw new RuntimeException("Vehicle not found with id: " + id);
        }
        vehicleRepository.deleteById(id);
    }
}