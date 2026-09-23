package it.carcacigiovanni.officinaapi.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "CLIENTE")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_Cliente")
    private Integer idCliente;

    @Column(name = "Nome", length = 50, nullable = false)
    private String nome;

    @Column(name = "Cognome", length = 50, nullable = false)
    private String cognome;

    @Column(name = "Telefono", length = 20)
    private String telefono;

    @Column(name = "Email", length = 100, unique = true)
    private String email;

    // Costruttore vuoto obbligatorio
    public Cliente() {}

    // --- GETTER E SETTER ---

    public Integer getIdCliente() { return idCliente; }
    public void setIdCliente(Integer idCliente) { this.idCliente = idCliente; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCognome() { return cognome; }
    public void setCognome(String cognome) { this.cognome = cognome; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}