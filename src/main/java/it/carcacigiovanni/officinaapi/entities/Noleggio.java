package it.carcacigiovanni.officinaapi.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
@Table(name = "NOLEGGIO")
public class Noleggio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_Noleggio")
    private Integer idNoleggio;

    @Column(name = "Giorni_Assegnati", nullable = false)
    private Integer giorniAssegnati;

    @ManyToOne
    @JoinColumn(name = "ID_Intervento", nullable = false)
    private Intervention intervention;

    @ManyToOne
    @JoinColumn(name = "Targa_Sostitutivo", nullable = false)
    private VeicoloSostitutivo veicoloSostitutivo;
}