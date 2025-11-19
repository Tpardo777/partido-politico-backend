package com.partido.core.services;


import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    /**
     * Envía el email con el token de reseteo.
     * @param paraEmail La dirección de email del destinatario.
     * @param token El token de reseteo generado.
     */
    public void enviarEmailDeReseteo(String paraEmail, String token) {
        SimpleMailMessage message = new SimpleMailMessage();
        
        // Email "De". Puedes poner lo que quieras.
        message.setFrom("no-responder@partidopolitico.com"); 
        
        message.setTo(paraEmail);
        message.setSubject("Tu Token para Resetear Contraseña");
        
        // Este es el cuerpo del email
        message.setText(
            "Has solicitado un reseteo de contraseña.\n\n" +
            "Usa el siguiente token para cambiar tu contraseña (expira en 15 minutos):\n\n" +
            token + "\n\n" +
            "Si no solicitaste esto, ignora este email."
        );

        mailSender.send(message);
    }
}