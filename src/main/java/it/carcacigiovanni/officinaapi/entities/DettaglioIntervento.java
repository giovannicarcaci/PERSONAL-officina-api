package it.carcacigiovanni.officinaapi.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
@Table(name = "DETTAGLIO_INTERVENTO")
public class DettaglioIntervento {

    @EmbeddedId
    private DettaglioInterventoKey id;

    @ManyToOne
    @MapsId("idIntervento")
    @JoinColumn(name = "ID_Intervento")
    private Intervention intervention;

    @ManyToOne
    @MapsId("codiceArticolo")
    @JoinColumn(name = "Codice_Articolo")
    private Ricambio ricambio;

    @Column(name = "Quantita_Utilizzata", nullable = false)
    private Integer quantitaUtilizzata;
}