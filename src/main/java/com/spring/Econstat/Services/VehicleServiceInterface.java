package com.spring.Econstat.Service;


import com.spring.Econstat.Entities.Vehicle;

public interface VehicleServiceInterface {

    Vehicle saveVehicle(String type, String assurance , String immatricuel, String codeContrat);
    public String getAssuranceById(Long id);
    public String getImmatriculationCodeById(Long id);
    public String getContractCodeById(Long id);

    public String getTypeById(Long id);


}

