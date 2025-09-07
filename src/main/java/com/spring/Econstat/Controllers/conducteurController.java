package com.spring.Econstat.Controllers;

import com.spring.Econstat.Entities.Conducteur;
import com.spring.Econstat.Service.ConducteurServiceInterface;
import jakarta.mail.MessagingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

@RestController
@RequestMapping("/api/conducteurs")
@CrossOrigin(origins = "http://localhost:4200")



public class conducteurController {

    @Autowired
    private ConducteurServiceInterface conducteurService;


    // Endpoint pour créer un nouveau véhicule
    @PostMapping("/addConducteur")
    public ResponseEntity<Conducteur> saveConducteur(@RequestBody Conducteur conducteur) {
        Conducteur newConducteur = conducteurService.saveConducteur(conducteur.getNomConducteur(),conducteur.getPrenomConducteur(),conducteur.getTelephone(),conducteur.getEmail());
        return new ResponseEntity<>(newConducteur, HttpStatus.OK);
    }

//    // enovoyer url par email
//    @PostMapping("/sendEmail")
//    public ResponseEntity<String> sendEmail(@RequestParam String email, @RequestParam String url) {
//
//        conducteurService.sendUrlByEmail(email,url);
//        return new ResponseEntity<>("Email sent successfully to " + email, HttpStatus.OK);
//
//    }
    @PostMapping("/sendEmail")
    public ResponseEntity<String> sendEmail(@RequestBody Map<String, String> requestData) {
        String email = requestData.get("email");
        String url = requestData.get("url");

        conducteurService.sendUrlByEmail(email, url);
        return new ResponseEntity<>(HttpStatus.OK);
    }
    @PostMapping("/sendPdfByEmail")
    public ResponseEntity<String> sendPdfByEmail(@RequestParam String email, @RequestParam MultipartFile pdfFile) {
        try {
            byte[] pdfBytes = pdfFile.getBytes();
            conducteurService.sendPDFByEmail(email, pdfBytes, pdfFile.getOriginalFilename());
            return new ResponseEntity<>( HttpStatus.OK);
        } catch (IOException e) {
            e.printStackTrace();
            return new ResponseEntity<>( HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }







}

