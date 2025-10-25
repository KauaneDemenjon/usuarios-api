package com.VMTecnologia.usuarios.api.service;

import com.VMTecnologia.usuarios.api.model.Email;
import com.VMTecnologia.usuarios.api.utils.ApiResponseFactory;
import com.VMTecnologia.usuarios.api.utils.ResponseMessages;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
    @Value("${spring.mail.username}")
    private String remetente;

    private JavaMailSender javaMailSender;

    @Autowired
    public EmailService (JavaMailSender javaMailSender) {
        this.javaMailSender = javaMailSender;
    }

    public boolean enviarEmail(Email email) {
        try {
            SimpleMailMessage simpleMailMessage = new SimpleMailMessage();
            simpleMailMessage.setFrom(remetente);
            simpleMailMessage.setTo(email.getEmailDestino());
            simpleMailMessage.setSubject(email.getAssunto());
            simpleMailMessage.setText(email.getMensagem());
            javaMailSender.send(simpleMailMessage);
            return true;
        }catch(Exception e) {
            System.out.println(ResponseMessages.EMAIL_NAO_ENVIADO + e.getLocalizedMessage());
            return false;
        }
    }
}