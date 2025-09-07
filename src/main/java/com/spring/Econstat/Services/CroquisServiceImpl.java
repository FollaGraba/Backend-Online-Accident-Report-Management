package com.spring.Econstat.Service;

import com.spring.Econstat.Entities.Croquis;
import com.spring.Econstat.Entities.Vehicle;
import com.spring.Econstat.Reposotories.CroquisRepository;
import com.spring.Econstat.Reposotories.VehicleReposotory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class CroquisServiceImpl implements CroquisServiceInterface {

    private final CroquisRepository croquisRepository;

    // Autowiring through constructor
    @Autowired
    public CroquisServiceImpl(CroquisRepository  croquisRepository) {
        this.croquisRepository = croquisRepository;
    }

    @Override
    public Croquis saveCroquis(List<String> imagePartsIds) {
        Croquis croquis = new Croquis();
        croquis.setImagePartsIds(imagePartsIds);


        return croquisRepository.save(croquis);
    }
}
