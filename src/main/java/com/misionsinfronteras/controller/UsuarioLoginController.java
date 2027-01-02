package com.misionsinfronteras.controller;

import com.misionsinfronteras.dto.*;
import com.misionsinfronteras.service.RecuperacionPasswordService;
import com.misionsinfronteras.service.UsuarioLoginService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class UsuarioLoginController {

    @Autowired
    private UsuarioLoginService usuarioLoginService;



    @Autowired
    private RecuperacionPasswordService recuperacionPasswordService;

    @PostMapping("/login")
    @ResponseStatus(HttpStatus.OK)
    public UsuarioLoginResponseDTO login(
            @RequestBody UsuarioLoginDTO request) {

        return usuarioLoginService.login(request);
    }

    @PostMapping("/registro")
    @ResponseStatus(HttpStatus.CREATED)
    public UsuarioLoginResponseDTO registro(@Valid @RequestBody UsuarioRegistroDTO request) {
        return usuarioLoginService.registro(request);
    }


    @PostMapping("/recuperar-password")
    @ResponseStatus(HttpStatus.OK)
    public Map<String, String> recuperarPassword(
            @Valid @RequestBody SolicitarRecuperacionDTO request) {

        recuperacionPasswordService.solicitarRecuperacion(request.email());

        return Map.of(
                "mensaje",
                "Si el correo está registrado, recibirás un enlace para restablecer tu contraseña."
        );
    }

    @PostMapping("/restablecer-password")
    @ResponseStatus(HttpStatus.OK)
    public Map<String, String> restablecerPassword(
            @Valid @RequestBody RestablecerPasswordDTO request) {

        recuperacionPasswordService.restablecerPassword(
                request.token(),
                request.nuevaPassword()
        );

        return Map.of(
                "mensaje",
                "Tu contraseña fue restablecida correctamente."
        );
    }

}