package it.carcacigiovanni.officinaapi.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@Entity
@Table(name = "INTERVENTO")
public class Intervention {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_Intervento")
    private Integer idIntervention;

    @Column(name = "Tipo_Intervento", nullable = false)
    private String InterventionType;

    @Column(name = "Data_Inizio", nullable = false)
    private LocalDate startDate;

    @Column(name = "Data_Fine")
    private LocalDate endDate;

    @Column(name = "Ore_Manodopera")
    private Double laborHours = 0.0;

    @Column(name = "Costo_Manodopera")
    private Double laborCost = 0.0;

    @Column(name = "Diagnosi", columnDefinition = "TEXT")
    private String diagnostic;

    @ManyToOne
    @JoinColumn(name = "Targa", nullable = false)
    private Vehicle vehicle;

    @ManyToOne
    @JoinColumn(name = "ID_Promo")
    private Promotion promotion;
}