package it.carcacigiovanni.officinaapi.entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "VEICOLO")
public class Veicolo {

    @Id
    @Column(name = "Targa", length = 10)
    private String targa;

    @Column(name = "Marca", length = 30, nullable = false)
    private String marca;

    @Column(name = "Modello", length = 50, nullable = false)
    private String modello;

    @Column(name = "Anno")
    private Integer anno;

    @Column(name = "Km_Attuali")
    private Integer kmAttuali;

    @Column(name = "Data_Scadenza_Revisione")
    private LocalDate dataScadenzaRevisione;

    // --- ECCO LA FOREIGN KEY ---
    @ManyToOne
    @JoinColumn(name = "ID_Cliente", nullable = false)
    private Cliente cliente;

    // Costruttore vuoto obbligatorio
    public Veicolo() {}

    // --- GETTER E SETTER ---

    public String getTarga() { return targa; }
    public void setTarga(String targa) { this.targa = targa; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModello() { return modello; }
    public void setModello(String modello) { this.modello = modello; }

    public Integer getAnno() { return anno; }
    public void setAnno(Integer anno) { this.anno = anno; }

    public Integer getKmAttuali() { return kmAttuali; }
    public void setKmAttuali(Integer kmAttuali) { this.kmAttuali = kmAttuali; }

    public LocalDate getDataScadenzaRevisione() { return dataScadenzaRevisione; }
    public void setDataScadenzaRevisione(LocalDate dataScadenzaRevisione) { this.dataScadenzaRevisione = dataScadenzaRevisione; }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }
}