package com.misionsinfronteras.repository;

import com.misionsinfronteras.model.Recurso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecursoRepository extends JpaRepository<Recurso, Long>, JpaSpecificationExecutor<Recurso> {

    List<Recurso> findByIdioma_IdiomaId(Long idiomaId);

    List<Recurso> findByCategoria_CategoriaId(Long categoriaId);

    List<Recurso> findByTipoRecurso_TipoRecursoId(Long tipoRecursoId);

}
