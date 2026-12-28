
package com.misionsinfronteras.service.impl;

import com.misionsinfronteras.service.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailServiceImpl implements EmailService {

    private final JavaMailSender mailSender;

    @Value("${spring.mail.from}")
    private String remitente;

    @Override
    public void enviarCorreoRecuperacion(String destinatario, String enlace) {

        SimpleMailMessage mensaje = new SimpleMailMessage();

        mensaje.setFrom(remitente);
        mensaje.setTo(destinatario);
        mensaje.setSubject("Recuperación de contraseña - Misión Sin Fronteras");

        mensaje.setText("""
                Hola,

                Recibimos una solicitud para restablecer tu contraseña de Misión Sin Fronteras.

                Para crear una nueva contraseña, ingresá al siguiente enlace:

                %s

                Este enlace tiene una validez de 30 minutos y solo puede utilizarse una vez.

                Si no solicitaste este cambio, podés ignorar este correo.

                Misión Sin Fronteras
                """.formatted(enlace));

        mailSender.send(mensaje);
    }
}
