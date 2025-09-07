package com.spring.Econstat.Service;


import com.spring.Econstat.Entities.Assure;
import com.spring.Econstat.Reposotories.AssureRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AssureServiceImpl implements AssureServiceInterface {

    private final AssureRepository assureRepository;

    // Autowiring through constructor
    @Autowired
    public AssureServiceImpl(AssureRepository assureRepository) {
        this.assureRepository = assureRepository;
    }
    @Override
    public Assure saveAssure(String nomAssure, String prenomAssure, String codePostalAssure) {
        Assure assure = new Assure();
        assure.setNomAssure(nomAssure);
        assure.setPrenomAssure(prenomAssure);
        assure.setCodePostalAssure(codePostalAssure);
        return assureRepository.save(assure);
    }
}



