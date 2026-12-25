package com.misionsinfronteras.service.impl;

import com.misionsinfronteras.dto.PerfilActualizarDTO;
import com.misionsinfronteras.dto.PerfilDTO;
import com.misionsinfronteras.exception.BadRequestException;
import com.misionsinfronteras.exception.ResourceNotFoundException;
import com.misionsinfronteras.model.PerfilUsuario;
import com.misionsinfronteras.model.UsuarioLogin;
import com.misionsinfronteras.repository.PerfilUsuarioRepository;
import com.misionsinfronteras.service.PerfilService;
import com.misionsinfronteras.service.UsuarioActualService;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@Service
public class PerfilServiceImpl implements PerfilService {

    private static final long MAX_FOTO_BYTES = 2L * 1024 * 1024;
    private static final Map<String, String> EXTENSIONES =
            Map.of("image/jpeg", "jpg", "image/png", "png", "image/webp", "webp");


    private final PerfilUsuarioRepository perfilUsuarioRepository;

    private final UsuarioActualService usuarioActualService;

    private final String carpetaBase;

    public PerfilServiceImpl(
            PerfilUsuarioRepository repository,
            UsuarioActualServiceImpl usuarioActual,
            @Value("${app.uploads.dir:uploads}") String carpetaBase
    ) {
        this.perfilUsuarioRepository = repository;
        this.usuarioActualService = usuarioActual;
        this.carpetaBase = carpetaBase;
    }
    @Override
    @Transactional
    public PerfilDTO findAll() {
        UsuarioLogin usuario = usuarioActualService.actual();
        return aDto(obtenerOCrear(usuario.getIdUser()), usuario);
    }
    @Override
    @Transactional
    public PerfilDTO update(PerfilActualizarDTO dto) {
        UsuarioLogin usuario = usuarioActualService.actual();
        PerfilUsuario perfil = obtenerOCrear(usuario.getIdUser());

        perfil.setNombrePublico(vacioANulo(dto.getNombrePublico()));
        perfil.setBiografia(vacioANulo(dto.getBiografia()));
        perfil.setFechaNacimiento(dto.getFechaNacimiento());

        return aDto(perfilUsuarioRepository.save(perfil), usuario);
    }

    @Override
    @Transactional
    public PerfilDTO savePhoto(MultipartFile archivo) {
        UsuarioLogin usuario = usuarioActualService.actual();

        Optional.ofNullable(archivo)
                .orElseThrow(() -> new BadRequestException("Elige una imagen"));

        String extension = EXTENSIONES.get(archivo.getContentType());
        Optional.ofNullable(extension)
                .orElseThrow(()-> new BadRequestException("Solo se aceptan imágenes JPG, PNG o WebP."));

        if (archivo.getSize() > MAX_FOTO_BYTES) {
            throw new BadRequestException("La imagen no puede pesar más de 2 MB.");
        }

        try {
            byte[] bytes = archivo.getBytes();
            if (!firmaValida(bytes, extension)) {
                throw new BadRequestException("El archivo no es una imagen válida.");
            }

            Path carpeta = carpetaFotos();
            Files.createDirectories(carpeta);
            String nombre = usuario.getIdUser() + "-" + UUID.randomUUID() + "." + extension;
            Files.write(carpeta.resolve(nombre), bytes);

            PerfilUsuario perfil = obtenerOCrear(usuario.getIdUser());
            String anterior = perfil.getFotoPerfil();
            perfil.setFotoPerfil(nombre);
            perfilUsuarioRepository.save(perfil);

            if (anterior != null) {
                Files.deleteIfExists(carpeta.resolve(anterior).normalize());
            }
            return aDto(perfil, usuario);

        } catch (IOException e) {
            throw new IllegalStateException("No se pudo guardar la foto.", e);
        }
    }


    public Resource foto(String nombre) {
        if (nombre == null || !nombre.matches("[A-Za-z0-9._-]+")) {
            throw new ResourceNotFoundException("Foto no encontrada");
        }
        Path carpeta = carpetaFotos();
        Path archivo = carpeta.resolve(nombre).normalize();
        if (!archivo.startsWith(carpeta) || !Files.isRegularFile(archivo)) {
            throw new ResourceNotFoundException("Foto no encontrada");
        }
        try {
            return new UrlResource(archivo.toUri());
        } catch (MalformedURLException e) {
            throw new ResourceNotFoundException("Foto no encontrada");
        }
    }


    private Path carpetaFotos() {
        return Paths.get(carpetaBase, "perfiles").toAbsolutePath().normalize();
    }

    private PerfilUsuario obtenerOCrear(Long usuarioId) {
        return perfilUsuarioRepository.findByUsuarioId(usuarioId).orElseGet(() -> {
            PerfilUsuario nuevo = new PerfilUsuario();
            nuevo.setUsuarioId(usuarioId);
            return perfilUsuarioRepository.save(nuevo);
        });
    }

    private PerfilDTO aDto(PerfilUsuario p, UsuarioLogin u) {
        PerfilDTO dto = new PerfilDTO();
        dto.setUsuarioId(u.getIdUser());
        dto.setUserName(u.getUserName());
        dto.setRol(u.getRol());
        dto.setNombrePublico(p.getNombrePublico());
        dto.setBiografia(p.getBiografia());
        dto.setFechaNacimiento(p.getFechaNacimiento());
        dto.setFotoPerfil(p.getFotoPerfil());
        return dto;
    }

    private String vacioANulo(String s) {
        return (s == null || s.isBlank()) ? null : s.trim();
    }


    private boolean firmaValida(byte[] b, String extension) {
        switch (extension) {
            case "jpg":
                return b.length > 3 && (b[0] & 0xFF) == 0xFF && (b[1] & 0xFF) == 0xD8;
            case "png":
                return b.length > 8 && (b[0] & 0xFF) == 0x89 && b[1] == 'P' && b[2] == 'N' && b[3] == 'G';
            case "webp":
                return b.length > 12 && b[0] == 'R' && b[1] == 'I' && b[2] == 'F' && b[3] == 'F'
                        && b[8] == 'W' && b[9] == 'E' && b[10] == 'B' && b[11] == 'P';
            default:
                return false;
        }
    }
}
