package it.carcacigiovanni.officinaapi.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "CLIENTE")
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_Cliente")
    private Integer idClient;

    @Column(name = "Nome", length = 50, nullable = false)
    private String name;

    @Column(name = "Cognome", length = 50, nullable = false)
    private String surname;

    @Column(name = "Telefono", length = 20)
    private String phone;

    @Column(name = "Email", length = 100, unique = true)
    private String email;

    // Costruttore vuoto obbligatorio
    public Client() {}

    // --- GETTER E SETTER ---

    public Integer getIdClient() { return idClient; }
    public void setIdClient(Integer idCliente) { this.idClient = idCliente; }

    public String getName() { return name; }
    public void setName(String nome) { this.name = nome; }

    public String getSurname() { return surname; }
    public void setSurname(String cognome) { this.surname = cognome; }

    public String getPhone() { return phone; }
    public void setPhone(String telefono) { this.phone = telefono; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}