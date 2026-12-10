package com.misionsinfronteras.repository.specification;

import com.misionsinfronteras.model.Recurso;
import org.springframework.data.jpa.domain.Specification;

public class RecursoSpecification {

    public static Specification<Recurso> tieneIdioma (Long idiomaId){
        return ((root, query, cb) -> (idiomaId == null)
                ? cb.conjunction()
                : cb.equal(root.get("idioma").get("idiomaId"), idiomaId));
    }

    public static Specification<Recurso> tieneCategoria (Long categoriaId) {
        return ((root, query, cb) -> (categoriaId == null)
                ? cb.conjunction()
                : cb.equal(root.get("categoria").get("categoriaId"), categoriaId));
    }
    public static Specification<Recurso> tieneTipoRecurso (Long tipoRecursoId) {
        return ((root, query, cb) -> (tipoRecursoId == null)
                ? cb.conjunction()
                : cb.equal(root.get("tipoRecurso").get("tipoRecursoId"), tipoRecursoId));
    }
}