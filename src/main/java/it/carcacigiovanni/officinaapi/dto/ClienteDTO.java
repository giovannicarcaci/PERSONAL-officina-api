package it.carcacigiovanni.officinaapi.dto;

import lombok.Data;

@Data
public class ClienteDTO {
    private Integer idCliente;
    private String nome;
    private String cognome;
    private String email;
    private String telefono;
}