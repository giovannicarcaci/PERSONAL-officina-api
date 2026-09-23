package it.carcacigiovanni.officinaapi.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Entity
@Table(name = "APPUNTAMENTO")
public class Appuntamento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_Appuntamento")
    private Integer idAppuntamento;

    @Column(name = "DataOra", nullable = false)
    private LocalDateTime dataOra;

    @Column(name = "Stato_Accettazione")
    private String statoAccettazione;

    @ManyToOne
    @JoinColumn(name = "Targa", nullable = false)
    private Veicolo veicolo;
}