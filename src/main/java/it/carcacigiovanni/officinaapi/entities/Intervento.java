package it.carcacigiovanni.officinaapi.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@Entity
@Table(name = "INTERVENTO")
public class Intervento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_Intervento")
    private Integer idIntervento;

    @Column(name = "Tipo_Intervento", nullable = false)
    private String tipoIntervento;

    @Column(name = "Data_Inizio", nullable = false)
    private LocalDate dataInizio;

    @Column(name = "Data_Fine")
    private LocalDate dataFine;

    @Column(name = "Ore_Manodopera")
    private Double oreManodopera = 0.0;

    @Column(name = "Costo_Manodopera")
    private Double costoManodopera = 0.0;

    @Column(name = "Diagnosi", columnDefinition = "TEXT")
    private String diagnosi;

    @ManyToOne
    @JoinColumn(name = "Targa", nullable = false)
    private Veicolo veicolo;

    @ManyToOne
    @JoinColumn(name = "ID_Promo")
    private Promozione promozione;
}