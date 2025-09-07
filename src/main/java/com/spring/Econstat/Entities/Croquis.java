package com.spring.Econstat.Entities;
import jakarta.persistence.*;
import java.util.List;

@Entity
public class Croquis {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ElementCollection
    private List<String> imagePartsIds;

    // Constructeurs
    public Croquis() {
    }

    public Croquis(List<String> imagePartsIds) {
        this.imagePartsIds = imagePartsIds;
    }

    // Getters et Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public List<String> getImagePartsIds() {
        return imagePartsIds;
    }

    public void setImagePartsIds(List<String> imagePartsIds) {
        this.imagePartsIds = imagePartsIds;
    }
}

