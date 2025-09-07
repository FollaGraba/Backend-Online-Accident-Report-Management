package com.spring.Econstat.Controllers;

import com.spring.Econstat.Entities.Vehicle;
import com.spring.Econstat.Service.VehicleServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/vehicles")



    public class vehicleController {

        @Autowired
        private VehicleServiceInterface vehicleService;



        // Endpoint pour créer un nouveau véhicule
        @PostMapping("/addVehicle")
        public ResponseEntity<Vehicle> saveVehicle(@RequestBody Vehicle vehicle) {
            Vehicle newVehicle = vehicleService.saveVehicle(vehicle.getType(),vehicle.getAssurance(),vehicle.getImmatriculationCode(),vehicle.getContractCode());
            return new ResponseEntity<>(newVehicle, HttpStatus.OK);
        }

    }
