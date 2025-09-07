package com.spring.Econstat.Entities;

import jakarta.persistence.*;

@Entity

public class Assure {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nomAssure;
    private String prenomAssure;
    private String codePostalAssure;

    // Constructeurs, getters et setters

    public Assure() {
    }

    public Assure(String nomAssure, String prenomAssure, String codePostalAssure) {
        this.nomAssure = nomAssure;
        this.prenomAssure = prenomAssure;
        this.codePostalAssure = codePostalAssure;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNomAssure() {
        return nomAssure;
    }

    public void setNomAssure(String nomAssure) {
        this.nomAssure = nomAssure;
    }

    public String getPrenomAssure() {
        return prenomAssure;
    }

    public void setPrenomAssure(String prenomAssure) {
        this.prenomAssure = prenomAssure;
    }

    public String getCodePostalAssure() {
        return codePostalAssure;
    }

    public void setCodePostalAssure(String codePostalAssure) {
        this.codePostalAssure = codePostalAssure;
    }
}

