package com.misionsinfronteras.service.impl;

import com.misionsinfronteras.model.UsuarioLogin;
import com.misionsinfronteras.repository.UsuarioLoginRepository;
import com.misionsinfronteras.service.UsuarioActualService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;


@Service
public class UsuarioActualServiceImpl implements UsuarioActualService {

    @Autowired
    private UsuarioLoginRepository usuarioLoginRepository;

    public UsuarioActualServiceImpl(UsuarioLoginRepository usuarioLoginRepository) {
        this.usuarioLoginRepository = usuarioLoginRepository;
    }

    @Override
    @Transactional
    public UsuarioLogin actual() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        if (auth == null || !auth.isAuthenticated() || auth instanceof AnonymousAuthenticationToken) {
            throw new IllegalStateException("No hay una sesión iniciada.");
        }

        return usuarioLoginRepository.findByUserName(auth.getName())
                .orElseThrow(() -> new IllegalStateException("No se encontró la cuenta de la sesión."));
    }

    public Long idActual() {
        return actual().getIdUser();
    }
}
