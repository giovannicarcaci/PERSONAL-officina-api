package it.carcacigiovanni.officinaapi.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;

@Data
@NoArgsConstructor
@Embeddable
public class DettaglioInterventoKey implements Serializable {
    @Column(name = "ID_Intervento")
    private Integer idIntervento;

    @Column(name = "Codice_Articolo", length = 50)
    private String codiceArticolo;
}