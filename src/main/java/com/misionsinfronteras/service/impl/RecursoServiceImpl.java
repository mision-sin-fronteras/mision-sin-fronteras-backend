package com.misionsinfronteras.service.impl;

import com.misionsinfronteras.dto.RecursoDTO;
import com.misionsinfronteras.model.*;
import com.misionsinfronteras.repository.CategoriaRepository;
import com.misionsinfronteras.repository.IdiomaRepository;
import com.misionsinfronteras.repository.RecursoRepository;
import com.misionsinfronteras.repository.TipoRecursoRepository;
import com.misionsinfronteras.repository.specification.RecursoSpecification;
import com.misionsinfronteras.service.RecursoService;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class RecursoServiceImpl implements RecursoService {

    @Autowired
    private RecursoRepository recursoRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    private TipoRecursoRepository tipoRecursoRepository;

    @Autowired
    private IdiomaRepository idiomaRepository;

    @Autowired
    private ModelMapper modelMapper;


    @Override
    @Transactional

    public List<RecursoDTO> findAll(){
        List<Recurso> listaRecursos = recursoRepository.findAll();
        return listaRecursos.stream()
                .map(lista-> modelMapper.map(lista, RecursoDTO.class))
                .toList();
    }

    @Override
    @Transactional
    public RecursoDTO findById(Long recursoId){
        Recurso listaRecursosId = recursoRepository.findById(recursoId)
                .orElseThrow(()-> new NotFoundException("No se encontro la id del recurso"));
        return modelMapper.map(listaRecursosId, RecursoDTO.class);

    }

    @Override
    @Transactional
    public List<RecursoDTO> findByIdioma(Long idiomaId) {
        if (!idiomaRepository.existsById(idiomaId)) {
            throw new NotFoundException("El idioma ingresado no existe");
        }
        return recursoRepository.findByIdioma_IdiomaId(idiomaId)
                .stream()
                .map(recurso -> modelMapper.map(recurso, RecursoDTO.class))
                .toList();
    }

    @Override
    @Transactional
    public List<RecursoDTO> findByCategoria(Long categoriaId) {
        if (!categoriaRepository.existsById(categoriaId)) {
            throw new NotFoundException("La categoría ingresada no existe");
        }
        return recursoRepository.findByCategoria_CategoriaId(categoriaId)
                .stream()
                .map(recurso -> modelMapper.map(recurso, RecursoDTO.class))
                .toList();
    }

    @Override
    @Transactional
    public List<RecursoDTO> findByTipo(Long tipoRecursoId) {
        if (!tipoRecursoRepository.existsById(tipoRecursoId)) {
            throw new NotFoundException("El tipo de recurso ingresado no existe");
        }
        return recursoRepository.findByTipoRecurso_TipoRecursoId(tipoRecursoId)
                .stream()
                .map(recurso -> modelMapper.map(recurso, RecursoDTO.class))
                .toList();
    }

    @Override
    @Transactional
    public Page<RecursoDTO> filtros (int page, int size, Long idiomaId, Long categoriaId, Long tipoRecursoId){
        Specification<Recurso> spec = Specification
                .where(RecursoSpecification.tieneIdioma(idiomaId))
                .and(RecursoSpecification.tieneCategoria(categoriaId))
                .and(RecursoSpecification.tieneTipoRecurso(tipoRecursoId));

        Page<Recurso> recursos = recursoRepository.findAll(
                spec,
                PageRequest.of(page, size)
        );

        return recursos.map(recurso ->
                modelMapper.map(recurso, RecursoDTO.class));
    }

    @Override
    @Transactional
    public RecursoDTO saveRecurso(RecursoDTO recursoDTO) {
        Idioma idioma = idiomaRepository.findById(recursoDTO.getIdioma().getIdiomaId())
                .orElseThrow(() -> new NotFoundException("El idioma ingresado no existe"));

        TipoRecurso tipo = tipoRecursoRepository.findById(recursoDTO.getTipoRecurso().getTipoRecursoId())
                .orElseThrow(() -> new NotFoundException("El tipo de recurso ingresado no existe"));

        Optional<Categoria> categoria = Optional.ofNullable(recursoDTO.getCategoria().getCategoriaId())
                .flatMap(categoriaRepository::findById);

        if (recursoDTO.getCategoria().getCategoriaId() != null && categoria.isEmpty()) {
            throw new NotFoundException("La categoría ingresada no existe");
        }
        Recurso recurso = modelMapper.map(recursoDTO, Recurso.class);

        recurso.setIdioma(idioma);
        recurso.setTipoRecurso(tipo);
        categoria.ifPresent(recurso::setCategoria);

        Recurso recursoGuardado = recursoRepository.save(recurso);

        return modelMapper.map(recursoGuardado, RecursoDTO.class);
    }

    @Override
    @Transactional
    public RecursoDTO updateRecurso(RecursoDTO recursoDTO) {

        Recurso recurso = recursoRepository.findById(recursoDTO.getRecursoId())
                .orElseThrow(() -> new NotFoundException("El recurso ingresado no existe"));

        Idioma idioma = idiomaRepository.findById(recursoDTO.getIdioma().getIdiomaId())
                .orElseThrow(() -> new NotFoundException("El idioma ingresado no existe"));

        TipoRecurso tipo = tipoRecursoRepository.findById(recursoDTO.getTipoRecurso().getTipoRecursoId())
                .orElseThrow(() -> new NotFoundException("El tipo de recurso ingresado no existe"));

        Optional<Categoria> categoria = Optional.ofNullable(recursoDTO.getCategoria().getCategoriaId())
                .flatMap(categoriaRepository::findById);

        if (recursoDTO.getCategoria().getCategoriaId() != null && categoria.isEmpty()) {
            throw new NotFoundException("La categoría ingresada no existe");
        }

        modelMapper.map(recursoDTO, recurso);

        recurso.setIdioma(idioma);
        recurso.setTipoRecurso(tipo);
        categoria.ifPresent(recurso::setCategoria);

        Recurso recursoActualizado = recursoRepository.save(recurso);

        return modelMapper.map(recursoActualizado, RecursoDTO.class);
    }

    @Override
    @Transactional
    public void publicarRecurso(Long recursoId) {
        Recurso recurso = recursoRepository.findById(recursoId)
                .orElseThrow(() -> new NotFoundException(
                        "El recurso ingresado no existe"));
        recurso.setEstado(EstadoRecurso.PUBLICADO);

        recursoRepository.save(recurso);
    }

    @Override
    @Transactional
    public void deleteRecurso(Long recursoId) {
        Recurso recurso = recursoRepository.findById(recursoId)
                .orElseThrow(() -> new NotFoundException(
                        "El recurso ingresado no existe"));

        recursoRepository.delete(recurso);
    }

}
