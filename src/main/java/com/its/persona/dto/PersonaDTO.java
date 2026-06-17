package com.its.persona.dto;

public class PersonaDTO {
    private Long id;
    private String nome;
    private String cognome;
    private Integer eta;
    private String email;
    private String indirizzo;

    public PersonaDTO() {}

    // Getter e Setter
    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }

    public void setNome(String nome) { this.nome = nome; }

    public String getCognome() { return cognome; }

    public void setCognome(String cognome) { this.cognome = cognome; }

    public Integer getEta() { return eta; }

    public void setEta(Integer eta) { this.eta = eta; }

    public String getEmail() { return email; }

    public void setEmail(String email) { this.email = email; }

    public String getIndirizzo() { return indirizzo; }

    public void setIndirizzo(String indirizzo) { this.indirizzo = indirizzo; }
}