package com.spring.Econstat.Entities;
import jakarta.persistence.*;


@Entity

public class Constat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long conducteurAId;
    private Long conducteurBId;
    private Long vehicleAId;
    private Long vehicleBId;
    private Long assureAId;
    private Long assureBId;

    private Long CroquisAId;

    private Long CroquisBId;

    public Constat(){}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getConducteurAId() {
        return conducteurAId;
    }

    public void setConducteurAId(Long conducteurAId) {
        this.conducteurAId = conducteurAId;
    }

    public Long getConducteurBId() {
        return conducteurBId;
    }

    public void setConducteurBId(Long conducteurBId) {
        this.conducteurBId = conducteurBId;
    }

    public Long getVehicleAId() {
        return vehicleAId;
    }

    public void setVehicleAId(Long vehicleAId) {
        this.vehicleAId = vehicleAId;
    }

    public Long getVehicleBId() {
        return vehicleBId;
    }

    public void setVehicleBId(Long vehicleBId) {
        this.vehicleBId = vehicleBId;
    }

    public Long getAssureAId() {
        return assureAId;
    }

    public void setAssureAId(Long assureAId) {
        this.assureAId = assureAId;
    }

    public Long getAssureBId() {
        return assureBId;
    }

    public void setAssureBId(Long assureBId) {
        this.assureBId = assureBId;
    }

    public Long getCroquisAId() {
        return CroquisAId;
    }

    public void setCroquisAId(Long croquisAId) {
        CroquisAId = croquisAId;
    }

    public Long getCroquisBId() {
        return CroquisBId;
    }

    public void setCroquisBId(Long croquisBId) {
        CroquisBId = croquisBId;
    }
}
