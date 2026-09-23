package it.carcacigiovanni.officinaapi.services;

import it.carcacigiovanni.officinaapi.dto.VeicoloDTO;
import it.carcacigiovanni.officinaapi.entities.Cliente;
import it.carcacigiovanni.officinaapi.entities.Veicolo;
import it.carcacigiovanni.officinaapi.repositories.ClienteRepository;
import it.carcacigiovanni.officinaapi.repositories.VeicoloRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class VeicoloService {

    @Autowired
    private VeicoloRepository veicoloRepository;

    @Autowired private ClienteRepository clienteRepository;

    public List<VeicoloDTO> getTuttiIVeicoli() {
        List<Veicolo> veicoliGrezzi = veicoloRepository.findAll();
        List<VeicoloDTO> veicoliPronti = new ArrayList<>();

        for (Veicolo v : veicoliGrezzi) {
            VeicoloDTO dto = new VeicoloDTO();
            dto.setTarga(v.getTarga());
            dto.setMarca(v.getMarca());
            dto.setModello(v.getModello());
            dto.setAnno(v.getAnno());
            dto.setKmAttuali(v.getKmAttuali());
            dto.setDataScadenzaRevisione(v.getDataScadenzaRevisione());

            // Estraiamo in sicurezza solo l'ID del cliente
            if (v.getCliente() != null) {
                dto.setIdProprietario(v.getCliente().getIdCliente());
            }

            veicoliPronti.add(dto);
        }
        return veicoliPronti;
    }

    public VeicoloDTO salvaVeicolo(VeicoloDTO dto){
        Veicolo entity= new Veicolo();
        entity.setTarga(dto.getTarga());
        entity.setMarca(dto.getMarca());
        entity.setModello(dto.getModello());
        entity.setAnno(dto.getAnno());
        entity.setKmAttuali(dto.getKmAttuali());
        entity.setDataScadenzaRevisione(dto.getDataScadenzaRevisione());

        //gestione foreign key: recuperiamo l'entity cliente tramite l'id
        if(dto.getIdProprietario() !=null){
            Cliente propietario= clienteRepository.findById(dto.getIdProprietario())
                    .orElseThrow(() -> new RuntimeException("Cliente non trovato nel db"));
            entity.setCliente(propietario);
        }
        veicoloRepository.save(entity);
        return dto;
    }
}