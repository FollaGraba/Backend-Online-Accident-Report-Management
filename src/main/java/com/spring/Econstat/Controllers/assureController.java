package com.spring.Econstat.Controllers;


import com.spring.Econstat.Entities.Assure;
import com.spring.Econstat.Service.AssureServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/assures")



public class assureController {

    @Autowired
    private AssureServiceInterface assureService;

    // Endpoint pour créer un nouveau assuré
    @PostMapping("/addAssure")
    public ResponseEntity<Assure> saveAssure(@RequestBody Assure assure) {
        Assure newAssure = assureService.saveAssure(assure.getNomAssure(),assure.getPrenomAssure(),assure.getCodePostalAssure());
        return new ResponseEntity<>(newAssure, HttpStatus.OK);
    }



}

