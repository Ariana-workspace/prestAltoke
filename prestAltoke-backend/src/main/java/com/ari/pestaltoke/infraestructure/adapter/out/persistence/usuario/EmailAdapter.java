package com.ari.pestaltoke.infraestructure.adapter.out.persistence.usuario;

import com.ari.pestaltoke.application.port.out.usuario.EmailPort;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

@Component
public class EmailAdapter implements EmailPort {
    private final JavaMailSender mailSender;
    private final String mensajero;

    public EmailAdapter(JavaMailSender mailSender, @Value("${spring.mail.username}") String mensajero) {
        this.mailSender = mailSender;
        this.mensajero = mensajero;
    }

    @Override
    public void enviarCorreo(String email, String link ) {
        SimpleMailMessage m = new SimpleMailMessage();
        m.setTo(email);
        m.setFrom(mensajero);
        m.setSubject("Recuperacion de contraseña");
        m.setText("Entra a este link para cambiar contraseña: "+ link );
        mailSender.send(m);
    }
}
