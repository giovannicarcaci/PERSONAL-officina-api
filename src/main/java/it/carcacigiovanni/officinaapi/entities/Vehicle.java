package it.carcacigiovanni.officinaapi.entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "VEICOLO")
public class Vehicle {

    @Id
    @Column(name = "Targa", length = 10)
    private String plate;

    @Column(name = "Marca", length = 30, nullable = false)
    private String brand;

    @Column(name = "Modello", length = 50, nullable = false)
    private String model;

    @Column(name = "Anno")
    private Integer year;

    @Column(name = "Km_Attuali")
    private Integer actualKM;

    @Column(name = "Data_Scadenza_Revisione")
    private LocalDate reviewExpirationdate;

    // --- ECCO LA FOREIGN KEY ---
    @ManyToOne
    @JoinColumn(name = "ID_Cliente", nullable = false)
    private Client client;

    // Costruttore vuoto obbligatorio
    public Vehicle() {}

    // --- GETTER E SETTER ---

    public String getPlate() { return plate; }
    public void setPlate(String targa) { this.plate = targa; }

    public String getBrand() { return brand; }
    public void setBrand(String marca) { this.brand = marca; }

    public String getModel() { return model; }
    public void setModel(String modello) { this.model = modello; }

    public Integer getYear() { return year; }
    public void setYear(Integer anno) { this.year = anno; }

    public Integer getActualKM() { return actualKM; }
    public void setActualKM(Integer kmAttuali) { this.actualKM = kmAttuali; }

    public LocalDate getReviewExpirationdate() { return reviewExpirationdate; }
    public void setReviewExpirationdate(LocalDate dataScadenzaRevisione) { this.reviewExpirationdate = dataScadenzaRevisione; }

    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }
}