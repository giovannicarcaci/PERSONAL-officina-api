package it.carcacigiovanni.officinaapi.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@Entity
@Table(name="PROMOZIONE")
public class Promotion {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="ID_Promo") private Integer idPromo;

    @Column(name = "Nome_Promo", length = 100, nullable = false)
    private String promoName;

    @Column(name = "Sconto_Percentuale", nullable = false)
    private Integer percentDiscount;

    @Column(name = "Data_Inizio", nullable = false)
    private LocalDate startDate;

    @Column(name = "Data_Fine", nullable = false)
    private LocalDate endDate;
}