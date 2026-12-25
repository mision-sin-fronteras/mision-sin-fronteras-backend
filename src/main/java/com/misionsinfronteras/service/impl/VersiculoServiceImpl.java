package com.misionsinfronteras.service.impl;

import com.misionsinfronteras.dto.GuardarVersiculoRequestDTO;
import com.misionsinfronteras.dto.ResaltarRequestDTO;
import com.misionsinfronteras.dto.VersiculoMarcadoDTO;
import com.misionsinfronteras.exception.BadRequestException;
import com.misionsinfronteras.exception.ResourceNotFoundException;
import com.misionsinfronteras.model.LibroBiblico;
import com.misionsinfronteras.model.TraduccionBiblica;
import com.misionsinfronteras.model.VersiculoGuardado;
import com.misionsinfronteras.model.VersiculoResaltado;
import com.misionsinfronteras.repository.LibroBiblicoRepository;
import com.misionsinfronteras.repository.TraduccionBiblicaRepository;
import com.misionsinfronteras.repository.VersiculoGuardadoRepository;
import com.misionsinfronteras.repository.VersiculoResaltadoRepository;
import com.misionsinfronteras.service.VersiculoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.TreeSet;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class VersiculoServiceImpl implements VersiculoService {

    @Autowired
    private  VersiculoGuardadoRepository guardadoRepository;

    @Autowired
    private  VersiculoResaltadoRepository resaltadoRepository;

    @Autowired
    private  LibroBiblicoRepository libroRepository;

    @Autowired
    private  TraduccionBiblicaRepository traduccionRepository;

    @Autowired
    private UsuarioActualServiceImpl usuarioActual;

    public VersiculoServiceImpl(
            VersiculoGuardadoRepository guardadoRepository,
            VersiculoResaltadoRepository resaltadoRepository,
            LibroBiblicoRepository libroRepository,
            TraduccionBiblicaRepository traduccionRepository,
            UsuarioActualServiceImpl usuarioActual
    ) {
        this.guardadoRepository = guardadoRepository;
        this.resaltadoRepository = resaltadoRepository;
        this.libroRepository = libroRepository;
        this.traduccionRepository = traduccionRepository;
        this.usuarioActual = usuarioActual;
    }

    @Override
    @Transactional(readOnly = true)
    public List<VersiculoMarcadoDTO> listarGuardados(String libroCodigo, Integer capitulo) {
        Long usuarioId = usuarioActual.idActual();
        List<VersiculoGuardado> lista;

        if (libroCodigo == null || libroCodigo.isBlank()) {
            lista = guardadoRepository.findByUsuarioIdOrderByFechaGuardadoDesc(usuarioId);
        } else {
            Optional<LibroBiblico> libro = libroRepository.findByCodigo(normalizar(libroCodigo));
            if (libro.isEmpty()) {
                return List.of();
            }
            lista = (capitulo == null)
                    ? guardadoRepository.findByUsuarioIdAndLibroIdOrderByFechaGuardadoDesc(usuarioId, libro.get().getId())
                    : guardadoRepository.findByUsuarioIdAndLibroIdAndCapituloOrderByVersiculoInicio(
                            usuarioId, libro.get().getId(), capitulo);
        }

        Catalogos c = catalogos(
                lista.stream().map(VersiculoGuardado::getTraduccionId).collect(Collectors.toSet()),
                lista.stream().map(VersiculoGuardado::getLibroId).collect(Collectors.toSet()));
        return lista.stream()
                .map(v -> construir(v.getId(), v.getTraduccionId(), v.getLibroId(), v.getCapitulo(),
                        v.getVersiculoInicio(), v.getVersiculoFin(), null, v.getFechaGuardado(), c))
                .toList();
    }

    @Override
    @Transactional
    public VersiculoMarcadoDTO guardar(GuardarVersiculoRequestDTO req) {
        Long usuarioId = usuarioActual.idActual();
        TraduccionBiblica traduccion = traduccion(req.getTraduccionId());
        LibroBiblico libro = obtenerOCrearLibro(req.getLibroCodigo());

        int inicio = req.getVersiculoInicio();
        int fin = req.getVersiculoFin() == null ? inicio : req.getVersiculoFin();
        if (fin < inicio) {
            throw new BadRequestException("El versículo final no puede ser menor que el inicial.");
        }

        VersiculoGuardado v = guardadoRepository
                .findByUsuarioIdAndTraduccionIdAndLibroIdAndCapituloAndVersiculoInicioAndVersiculoFin(
                        usuarioId, traduccion.getTraduccionId(), libro.getId(), req.getCapitulo(), inicio, fin)
                .orElseGet(() -> {
                    VersiculoGuardado nuevo = new VersiculoGuardado();
                    nuevo.setUsuarioId(usuarioId);
                    nuevo.setTraduccionId(traduccion.getTraduccionId());
                    nuevo.setLibroId(libro.getId());
                    nuevo.setCapitulo(req.getCapitulo());
                    nuevo.setVersiculoInicio(inicio);
                    nuevo.setVersiculoFin(fin);
                    return guardadoRepository.save(nuevo);
                });

        Catalogos c = new Catalogos(Map.of(traduccion.getTraduccionId(), traduccion), Map.of(libro.getId(), libro));
        return construir(v.getId(), v.getTraduccionId(), v.getLibroId(), v.getCapitulo(),
                v.getVersiculoInicio(), v.getVersiculoFin(), null, v.getFechaGuardado(), c);
    }
    @Override
    @Transactional
    public void quitarGuardado(Long id) {
        VersiculoGuardado v = guardadoRepository.findByIdAndUsuarioId(id, usuarioActual.idActual())
                .orElseThrow(() -> new ResourceNotFoundException("Versículo guardado no encontrado: " + id));
        guardadoRepository.delete(v);
    }


    @Override
    @Transactional(readOnly = true)
    public List<VersiculoMarcadoDTO> listarResaltados(String libroCodigo, Integer capitulo) {
        Long usuarioId = usuarioActual.idActual();
        List<VersiculoResaltado> lista;

        if (libroCodigo == null || libroCodigo.isBlank()) {
            lista = resaltadoRepository.findByUsuarioIdOrderByFechaResaltadoDesc(usuarioId);
        } else {
            Optional<LibroBiblico> libro = libroRepository.findByCodigo(normalizar(libroCodigo));
            if (libro.isEmpty()) {
                return List.of();
            }
            lista = (capitulo == null)
                    ? resaltadoRepository.findByUsuarioIdAndLibroIdOrderByFechaResaltadoDesc(usuarioId, libro.get().getId())
                    : resaltadoRepository.findByUsuarioIdAndLibroIdAndCapituloOrderByVersiculoInicio(
                            usuarioId, libro.get().getId(), capitulo);
        }
        return aDtoResaltados(lista);
    }

    @Override
    @Transactional
    public List<VersiculoMarcadoDTO> resaltar(ResaltarRequestDTO req) {
        Long usuarioId = usuarioActual.idActual();
        TraduccionBiblica traduccion = traduccion(req.getTraduccionId());
        LibroBiblico libro = obtenerOCrearLibro(req.getLibroCodigo());

        Set<Integer> versiculos = new TreeSet<>(req.getVersiculos());
        if (versiculos.stream().anyMatch(n -> n == null || n < 1)) {
            throw new BadRequestException("Los versículos deben ser números positivos.");
        }

        List<VersiculoResaltado> guardados = new ArrayList<>();
        for (Integer n : versiculos) {
            VersiculoResaltado r = resaltadoRepository
                    .findFirstByUsuarioIdAndLibroIdAndCapituloAndVersiculoInicio(usuarioId, libro.getId(), req.getCapitulo(), n)
                    .orElseGet(VersiculoResaltado::new);
            r.setUsuarioId(usuarioId);
            r.setTraduccionId(traduccion.getTraduccionId());
            r.setLibroId(libro.getId());
            r.setCapitulo(req.getCapitulo());
            r.setVersiculoInicio(n);
            r.setVersiculoFin(n);
            r.setColor(req.getColor().toUpperCase());
            guardados.add(resaltadoRepository.save(r));
        }
        return aDtoResaltados(guardados);
    }

    @Override
    @Transactional
    public void quitarResaltados(String libroCodigo, Integer capitulo, List<Integer> versiculos) {
        LibroBiblico libro = libroRepository.findByCodigo(normalizar(libroCodigo))
                .orElseThrow(() -> new ResourceNotFoundException("Libro no encontrado: " + libroCodigo));
        if (versiculos == null || versiculos.isEmpty()) {
            throw new BadRequestException("Elegí al menos un versículo.");
        }
        resaltadoRepository.deleteByUsuarioIdAndLibroIdAndCapituloAndVersiculoInicioIn(
                usuarioActual.idActual(), libro.getId(), capitulo, new HashSet<>(versiculos));
    }

    @Override
    @Transactional
    public void quitarResaltado(Long id) {
        VersiculoResaltado r = resaltadoRepository.findByIdAndUsuarioId(id, usuarioActual.idActual())
                .orElseThrow(() -> new ResourceNotFoundException("Resaltado no encontrado: " + id));
        resaltadoRepository.delete(r);
    }

    private List<VersiculoMarcadoDTO> aDtoResaltados(List<VersiculoResaltado> lista) {
        Catalogos c = catalogos(
                lista.stream().map(VersiculoResaltado::getTraduccionId).collect(Collectors.toSet()),
                lista.stream().map(VersiculoResaltado::getLibroId).collect(Collectors.toSet()));
        return lista.stream()
                .map(r -> construir(r.getId(), r.getTraduccionId(), r.getLibroId(), r.getCapitulo(),
                        r.getVersiculoInicio(), r.getVersiculoFin(), r.getColor(), r.getFechaResaltado(), c))
                .toList();
    }

    private record Catalogos(Map<Long, TraduccionBiblica> traducciones, Map<Long, LibroBiblico> libros) {}

    private Catalogos catalogos(Collection<Long> traduccionIds, Collection<Long> libroIds) {
        return new Catalogos(
                traduccionRepository.findAllById(traduccionIds).stream()
                        .collect(Collectors.toMap(TraduccionBiblica::getTraduccionId, Function.identity())),
                libroRepository.findAllById(libroIds).stream()
                        .collect(Collectors.toMap(LibroBiblico::getId, Function.identity())));
    }

    private VersiculoMarcadoDTO construir(Long id, Long traduccionId, Long libroId, Integer capitulo,
                                          Integer inicio, Integer fin, String color, LocalDateTime fecha, Catalogos c) {
        TraduccionBiblica t = c.traducciones().get(traduccionId);
        LibroBiblico l = c.libros().get(libroId);
        int hasta = (fin == null) ? inicio : fin;
        String codigo = l.getCodigo();

        VersiculoMarcadoDTO dto = new VersiculoMarcadoDTO();
        dto.setId(id);
        dto.setTraduccionId(traduccionId);
        dto.setBibleId(t == null ? null : t.getCodigoExterno());
        dto.setAbreviatura(t == null ? "" : t.getAbreviatura());
        dto.setLibroCodigo(codigo);
        dto.setLibroNombre(l.getNombre());
        dto.setLibroOrden(l.getOrden());
        dto.setCapitulo(capitulo);
        dto.setVersiculoInicio(inicio);
        dto.setVersiculoFin(hasta);
        dto.setColor(color);
        dto.setFecha(fecha);
        dto.setCapituloId(codigo + "." + capitulo);
        dto.setPasajeId(codigo + "." + capitulo + "." + inicio
                + (hasta > inicio ? "-" + codigo + "." + capitulo + "." + hasta : ""));
        return dto;
    }

    private TraduccionBiblica traduccion(Long id) {
        return traduccionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Traducción no encontrada: " + id));
    }


    private LibroBiblico obtenerOCrearLibro(String codigo) {
        String c = normalizar(codigo);
        return libroRepository.findByCodigo(c).orElseGet(() -> {
            LibroBiblico nuevo = new LibroBiblico();
            nuevo.setCodigo(c);
            nuevo.setNombre(c);
            nuevo.setOrden(libroRepository.findTopByOrderByOrdenDesc().map(l -> l.getOrden() + 1).orElse(1));
            return libroRepository.save(nuevo);
        });
    }

    private String normalizar(String codigo) {
        String c = codigo == null ? "" : codigo.trim().toUpperCase();
        if (!c.matches("[A-Z0-9]{2,10}")) {
            throw new BadRequestException("Código de libro inválido: " + codigo);
        }
        return c;
    }
}
