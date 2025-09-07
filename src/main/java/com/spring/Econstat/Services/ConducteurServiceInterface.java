package com.spring.Econstat.Service;

import com.spring.Econstat.Entities.Conducteur;

public interface ConducteurServiceInterface {
    Conducteur saveConducteur(String nomConducteur, String prenomConducteur ,String telephone, String email);
    public void sendUrlByEmail(String email, String url);
    public void sendPDFByEmail(String email, byte[] pdfBytes, String pdfFileName);



}
