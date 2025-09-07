package com.spring.Econstat.Service;



import jakarta.annotation.PostConstruct;


import com.spring.Econstat.Entities.Conducteur;
import com.spring.Econstat.Reposotories.ConducteurRepository;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.mail.MailException;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;



@Service
public class ConducteurServiceImpl implements ConducteurServiceInterface {

    private final ConducteurRepository conducteurRepository;
    private final JavaMailSender mailSender;




    // Autowiring through constructor
    @Autowired
    public ConducteurServiceImpl(ConducteurRepository conducteurRepository , JavaMailSender mailSender) {
        this.conducteurRepository = conducteurRepository;
        this.mailSender = mailSender;
    }

    @Override
    public Conducteur saveConducteur(String nomConducteur, String prenomConducteur,String telephone,  String email) {
        Conducteur conducteur = new Conducteur();
        conducteur.setNomConducteur(nomConducteur);
        conducteur.setPrenomConducteur(prenomConducteur);
        conducteur.setTelephone(telephone);
        conducteur.setEmail(email);

        return conducteurRepository.save(conducteur);
    }

    @Override
    public void sendUrlByEmail(String email, String url) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(email);
        message.setSubject("Compléter votre Econstat");
        message.setText(
                "Merci d'utiliser notre application Econstat. Pour compléter votre Econstat, veuillez cliquer sur le lien suivant " + url);
        try {
            mailSender.send(message);
        } catch (MailException e) {
            e.printStackTrace();
            // Vous pourriez aussi renvoyer une réponse d'erreur spécifique ici
            throw new RuntimeException("Failed to send email: " + e.getMessage());
        }
    }

    @Override
    public void sendPDFByEmail(String email, byte[] pdfBytes, String pdfFileName) {
        MimeMessage message = mailSender.createMimeMessage();

        try {
            MimeMessageHelper helper = new MimeMessageHelper(message, true);
            helper.setTo(email);
            helper.setSubject("Votre fichier PDF");
            helper.setText("Veuillez trouver ci-joint votre fichier PDF.");

            // Attach PDF
            helper.addAttachment(pdfFileName, new ByteArrayResource(pdfBytes));

            mailSender.send(message);
        } catch (MessagingException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to send email with PDF: " + e.getMessage());
        }
    }

}









