package com.spring.Econstat.Entities;


import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity

public class Vehicle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String type;
    private String assurance;
    private String immatriculationCode;
    private String contractCode;
    
// constructeur , getters et setters
    public Vehicle(Long id, String type, String assurance, String immatriculationCode, String contractCode) {
        this.id = id;
        this.type = type;
        this.assurance = assurance;
        this.immatriculationCode = immatriculationCode;
        this.contractCode = contractCode;
    }

    public Vehicle() {

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getAssurance() {
        return assurance;
    }

    public void setAssurance(String assurance) {
        this.assurance = assurance;
    }

    public String getImmatriculationCode() {
        return immatriculationCode;
    }

    public void setImmatriculationCode(String immatriculationCode) {
        this.immatriculationCode = immatriculationCode;
    }

    public String getContractCode() {
        return contractCode;
    }

    public void setContractCode(String contractCode) {
        this.contractCode = contractCode;
    }
}
