package it.carcacigiovanni.officinaapi.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
@Table(name = "RICAMBIO")
public class Ricambio {
    @Id
    @Column(name = "Codice_Articolo", length = 50)
    private String codiceArticolo;

    @Column(name = "Descrizione", length = 255, nullable = false)
    private String descrizione;

    @Column(name = "Prezzo_Unitario", nullable = false)
    private Double prezzoUnitario;

    @Column(name = "Giacenza")
    private Integer giacenza = 0;

    @ManyToOne
    @JoinColumn(name = "Partita_Iva", nullable = false)
    private Fornitore fornitore;
}