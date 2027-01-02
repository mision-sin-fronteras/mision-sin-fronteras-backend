package com.misionsinfronteras.service.impl;

import com.misionsinfronteras.dto.UsuarioLoginDTO;
import com.misionsinfronteras.dto.UsuarioLoginResponseDTO;
import com.misionsinfronteras.dto.UsuarioRegistroDTO;
import com.misionsinfronteras.exception.DuplicateResourceException;
import com.misionsinfronteras.model.UsuarioLogin;
import com.misionsinfronteras.model.UsuarioLoginDetailsImpl;
import com.misionsinfronteras.repository.UsuarioLoginRepository;
import com.misionsinfronteras.service.JwtService;
import com.misionsinfronteras.service.UsuarioLoginService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.util.regex.Pattern;

@Service
@RequiredArgsConstructor
public class UsuarioLoginServiceImpl implements UsuarioLoginService {

    private static final String ROL_POR_DEFECTO = "ADMIN";
    private static final String ROL_USUARIO = "USER";

    private final AuthenticationManager authenticationManager;
    private final UsuarioLoginRepository usuarioLoginRepository;
    private final PasswordEncoder passwordEncoder;
    private final ModelMapper modelMapper;
    private final JwtService jwtService;


    @Override
    public UsuarioLoginResponseDTO login(UsuarioLoginDTO request) {

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUserName(),
                        request.getPassword()
                )
        );

        SecurityContext context = SecurityContextHolder.createEmptyContext();
        context.setAuthentication(authentication);
        SecurityContextHolder.setContext(context);

        UsuarioLoginDetailsImpl userDetails =
                (UsuarioLoginDetailsImpl) authentication.getPrincipal();

        String role = userDetails.getAuthorities()
                .iterator()
                .next()
                .getAuthority()
                .replace("ROLE_", "");

        String token = jwtService.generateToken(
                userDetails.getUsername(),
                role
        );

        return new UsuarioLoginResponseDTO(
                userDetails.getUsername(),
                "Login exitoso",
                role,
                token
        );
    }


    @Override
    @Transactional
    public UsuarioLoginResponseDTO registro(UsuarioRegistroDTO request) {

        String userName = request.getUserName().trim();
        String email = request.getEmail().trim().toLowerCase();

        validarPassword(request.getPassword());

        if (usuarioLoginRepository.existsByUserName(userName)) {
            throw new DuplicateResourceException("Ese nombre de usuario ya está en uso");
        }

        if (usuarioLoginRepository.existsByEmail(email)) {
            throw new DuplicateResourceException(
                    "Ese correo electrónico ya está registrado"
            );
        }

        UsuarioLogin nuevo = new UsuarioLogin();
        nuevo.setUserName(userName);
        nuevo.setEmail(email);
        nuevo.setPassword(passwordEncoder.encode(request.getPassword()));
        nuevo.setRol(ROL_USUARIO);

        usuarioLoginRepository.save(nuevo);

        return new UsuarioLoginResponseDTO(userName, "Cuenta creada correctamente", ROL_USUARIO, null);
    }
    private static final Pattern PASSWORD_PATTERN = Pattern.compile(
            "^(?=.*[0-9])(?=.*[^\\p{L}\\p{N}\\s]).{8,}$"
    );

    private void validarPassword(String password) {
        if (password == null || !PASSWORD_PATTERN.matcher(password).matches()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La contraseña debe tener al menos 8 caracteres, un número y un carácter especial."
            );
        }
    }
}
