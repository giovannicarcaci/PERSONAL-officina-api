package it.carcacigiovanni.officinaapi.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Entity
@Table(name = "APPUNTAMENTO")
public class Appointment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_Appuntamento")
    private Integer idAppointment;

    @Column(name = "DataOra", nullable = false)
    private LocalDateTime hourDate;

    @Column(name = "Stato_Accettazione")
    private String acceptState;

    @ManyToOne
    @JoinColumn(name = "Targa", nullable = false)
    private Vehicle vehicle;
}