package com.spring.Econstat.Controllers;

import com.spring.Econstat.Entities.Croquis;

import com.spring.Econstat.Reposotories.CroquisRepository;
import com.spring.Econstat.Service.CroquisServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/croquis")
public class croquisController {

    @Autowired
    private CroquisServiceInterface croquisService;



    @PostMapping("/addCroquis")
    public ResponseEntity<Croquis> saveCroquis(@RequestBody Croquis croquis) {
        Croquis newCroquis = croquisService.saveCroquis(croquis.getImagePartsIds());
        return new ResponseEntity<>(newCroquis, HttpStatus.OK);
    }
}

