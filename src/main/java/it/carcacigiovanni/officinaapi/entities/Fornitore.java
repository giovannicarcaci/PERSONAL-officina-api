package it.carcacigiovanni.officinaapi.entities;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "FORNITORE")
@Data
@NoArgsConstructor
public class Fornitore {
    @Id @Column(name = "Partita_Iva", length = 11) private String partitaIva;
    @Column(name = "Ragione_Sociale", length = 100, nullable = false) private String ragioneSociale;
    @Column(name = "Telefono", length = 20) private String telefono;
    @Column(name = "Email", length = 100) private String email;
}