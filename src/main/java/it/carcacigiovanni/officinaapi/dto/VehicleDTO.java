package it.carcacigiovanni.officinaapi.dto;
import lombok.Data;
import java.time.LocalDate;

@Data
public class VehicleDTO {
    private String targa;
    private String marca;
    private String modello;
    private Integer anno;
    private Integer kmAttuali;
    private LocalDate dataScadenzaRevisione;
    private Integer idProprietario; // Solo l'ID, niente "loop infiniti"
}