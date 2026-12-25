package com.misionsinfronteras.controller;

import com.misionsinfronteras.dto.UsuarioLoginDTO;
import com.misionsinfronteras.dto.UsuarioLoginResponseDTO;
import com.misionsinfronteras.dto.UsuarioRegistroDTO;
import com.misionsinfronteras.service.UsuarioLoginService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class UsuarioLoginController {

    @Autowired
    private UsuarioLoginService usuarioLoginService;

    @Autowired
    private SecurityContextRepository securityContextRepository;

    @PostMapping("/login")
    @ResponseStatus(HttpStatus.OK)
    public UsuarioLoginResponseDTO login(@RequestBody UsuarioLoginDTO request,
                                         HttpServletRequest httpRequest,
                                         HttpServletResponse httpResponse) {
        UsuarioLoginResponseDTO response = usuarioLoginService.login(request);

        securityContextRepository.saveContext(
                SecurityContextHolder.getContext(),
                httpRequest,
                httpResponse
        );

        return response;
    }

    @PostMapping("/registro")
    @ResponseStatus(HttpStatus.CREATED)
    public UsuarioLoginResponseDTO registro(@Valid @RequestBody UsuarioRegistroDTO request) {
        return usuarioLoginService.registro(request);
    }
}