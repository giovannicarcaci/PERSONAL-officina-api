package it.carcacigiovanni.officinaapi.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@Entity
@Table(name = "SINISTRO")
public class Sinistro {
    @Id
    @Column(name = "Numero_Pratica", length = 50)
    private String numeroPratica;

    @Column(name = "Data_Apertura", nullable = false)
    private LocalDate dataApertura;

    @Column(name = "Compagnia_Assic", length = 100, nullable = false)
    private String compagniaAssic;

    @Column(name = "Copertura_Max")
    private Double coperturaMax;

    @OneToOne
    @JoinColumn(name = "ID_Intervento", nullable = false, unique = true)
    private Intervention intervention;
}