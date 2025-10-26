package com.VMTecnologia.usuarios.api.service;

import com.VMTecnologia.usuarios.api.model.Email;
import org.junit.jupiter.api.*;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;

class EmailServiceTest {


    @Mock
    private JavaMailSender javaMailSender;

    @InjectMocks
    private EmailService emailService; // supondo que sua classe se chame EmailService

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    @DisplayName("sucesso ao enviar email")
    void testEnviarEmail_Sucesso() {
        Email email = new Email("teste@teste.com", "Assunto", "Mensagem");

        // não precisa mockar o send, apenas verificar se não lança exceção
        boolean result = emailService.enviarEmail(email);

        assertTrue(result);
        verify(javaMailSender, times(1)).send(any(SimpleMailMessage.class));
    }

    @Test
    @DisplayName("Falha ao enviaar emial")
    void testEnviarEmail_Falha() {
        Email email = new Email("teste@teste.com", "Assunto", "Mensagem");

        doThrow(new RuntimeException("Erro")).when(javaMailSender).send(any(SimpleMailMessage.class));

        boolean result = emailService.enviarEmail(email);

        assertFalse(result);
        verify(javaMailSender, times(1)).send(any(SimpleMailMessage.class));
    }
}