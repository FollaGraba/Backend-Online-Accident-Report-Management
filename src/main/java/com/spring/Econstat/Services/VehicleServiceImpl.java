package com.spring.Econstat.Service;

import com.spring.Econstat.Entities.Vehicle;
import com.spring.Econstat.Reposotories.VehicleReposotory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class VehicleServiceImpl implements VehicleServiceInterface {

    private final VehicleReposotory vehicleRepository;

    // Autowiring through constructor
    @Autowired
    public VehicleServiceImpl(VehicleReposotory vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }
    @Override
    public Vehicle saveVehicle(String type, String assurance, String immatriculationCode, String contractCode) {
        Vehicle vehicle = new Vehicle();
        vehicle.setType(type);
        vehicle.setAssurance(assurance);
        vehicle.setImmatriculationCode(immatriculationCode);
        vehicle.setContractCode(contractCode);

        return vehicleRepository.save(vehicle);
    }

    @Override
    public String getTypeById(Long id) {
        Vehicle vehicle = vehicleRepository.findById(id).orElse(null);
        return (vehicle != null) ? vehicle.getType() : null;
    }

    @Override
    public String getAssuranceById(Long id) {
        Vehicle vehicle = vehicleRepository.findById(id).orElse(null);
        return (vehicle != null) ? vehicle.getAssurance() : null;
    }

    @Override
    public String getImmatriculationCodeById(Long id) {
        Vehicle vehicle = vehicleRepository.findById(id).orElse(null);
        return (vehicle != null) ? vehicle.getImmatriculationCode() : null;
    }

    @Override
    public String getContractCodeById(Long id) {
        Vehicle vehicle = vehicleRepository.findById(id).orElse(null);
        return (vehicle != null) ? vehicle.getContractCode() : null;
    }
}


