
package com.misionsinfronteras.service.impl;

import com.misionsinfronteras.model.RecuperacionPassword;
import com.misionsinfronteras.model.UsuarioLogin;
import com.misionsinfronteras.repository.RecuperacionPasswordRepository;
import com.misionsinfronteras.repository.UsuarioLoginRepository;
import com.misionsinfronteras.service.EmailService;
import com.misionsinfronteras.service.RecuperacionPasswordService;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.Base64;
import java.util.HexFormat;
import java.util.regex.Pattern;

@Service
@RequiredArgsConstructor
public class RecuperacionPasswordServiceImpl
        implements RecuperacionPasswordService {

    private final RecuperacionPasswordRepository recuperacionRepository;
    private final UsuarioLoginRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final EmailService emailService;

    private static final SecureRandom SECURE_RANDOM = new SecureRandom();

    private static final Pattern PASSWORD_PATTERN = Pattern.compile(
            "^(?=.*[0-9])(?=.*[^\\p{L}\\p{N}\\s]).{8,}$"
    );

    @Value("${app.frontend.url}")
    private String frontendUrl;

    @Override
    @Transactional
    public void solicitarRecuperacion(String email) {

        String correo = email.trim().toLowerCase();

        var usuarioOptional = usuarioRepository.findByEmail(correo);

        if (usuarioOptional.isEmpty()) {
            return;
        }

        UsuarioLogin usuario = usuarioOptional.get();

        LocalDateTime ahora = LocalDateTime.now();

        var solicitudesAnteriores =
                recuperacionRepository.findByUsuario_IdUserAndFechaUsoIsNull(usuario.getIdUser());

        solicitudesAnteriores.forEach(solicitud ->
                solicitud.setFechaUso(ahora)
        );

        recuperacionRepository.saveAll(solicitudesAnteriores);

        byte[] bytes = new byte[32];
        SECURE_RANDOM.nextBytes(bytes);

        String token = Base64.getUrlEncoder()
                .withoutPadding()
                .encodeToString(bytes);

        RecuperacionPassword recuperacion = new RecuperacionPassword();

        recuperacion.setUsuario(usuario);
        recuperacion.setTokenHash(generarHash(token));
        recuperacion.setFechaCreacion(ahora);
        recuperacion.setFechaExpiracion(ahora.plusMinutes(30));
        recuperacion.setFechaUso(null);

        recuperacionRepository.save(recuperacion);

        // Construir enlace para Angular.
        String enlace = frontendUrl
                + "/restablecer-password?token="
                + token;

        // Enviar correo.
        emailService.enviarCorreoRecuperacion(
                usuario.getEmail(),
                enlace
        );
    }

    @Override
    @Transactional
    public void restablecerPassword(String token, String nuevaPassword) {

        if (!PASSWORD_PATTERN.matcher(nuevaPassword).matches()) {
            throw new IllegalArgumentException("La contraseña debe tener al menos 8 caracteres, " + "un número y un carácter especial."
            );
        }

        String tokenHash = generarHash(token);
        RecuperacionPassword recuperacion =
                recuperacionRepository.findByTokenHash(tokenHash)
                        .orElseThrow(() -> new IllegalArgumentException("El enlace de recuperación no es válido."
                        ));

        LocalDateTime ahora = LocalDateTime.now();

        if (recuperacion.getFechaUso() != null) {
            throw new IllegalArgumentException("Este enlace ya fue utilizado.");
        }

        if (ahora.isAfter(recuperacion.getFechaExpiracion())) {
            throw new IllegalArgumentException("El enlace de recuperación ha expirado.");
        }


        UsuarioLogin usuario = recuperacion.getUsuario();

        usuario.setPassword(passwordEncoder.encode(nuevaPassword));

        usuarioRepository.save(usuario);

        recuperacion.setFechaUso(ahora);

        recuperacionRepository.save(recuperacion);
    }

    private String generarHash(String valor) {

        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");

            byte[] hash = digest.digest(
                    valor.getBytes(StandardCharsets.UTF_8)
            );

            return HexFormat.of().formatHex(hash);

        } catch (Exception e) {
            throw new IllegalStateException(
                    "No se pudo generar el hash del token.", e
            );
        }
    }
}
