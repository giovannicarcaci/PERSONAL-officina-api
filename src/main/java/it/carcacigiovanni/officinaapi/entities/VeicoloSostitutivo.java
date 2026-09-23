package it.carcacigiovanni.officinaapi.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
@Table(name = "VEICOLO_SOSTITUTIVO")
public class VeicoloSostitutivo {
    @Id
    @Column(name = "Targa_Sostitutivo", length = 10)
    private String targaSostitutivo;

    @Column(name = "Modello", length = 50, nullable = false)
    private String modello;

    @Column(name = "Costo_Giornaliero", nullable = false)
    private Double costoGiornaliero;

    @Column(name = "Stato_Disponibilita")
    private String statoDisponibilita;
}