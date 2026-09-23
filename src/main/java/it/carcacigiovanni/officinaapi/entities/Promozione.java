package it.carcacigiovanni.officinaapi.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@Entity
@Table(name="PROMOZIONE")
public class Promozione{
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="ID_Promo") private Integer idPromo;

    @Column(name = "Nome_Promo", length = 100, nullable = false)
    private String nomePromo;

    @Column(name = "Sconto_Percentuale", nullable = false)
    private Integer scontoPercentuale;

    @Column(name = "Data_Inizio", nullable = false)
    private LocalDate dataInizio;

    @Column(name = "Data_Fine", nullable = false)
    private LocalDate dataFine;
}