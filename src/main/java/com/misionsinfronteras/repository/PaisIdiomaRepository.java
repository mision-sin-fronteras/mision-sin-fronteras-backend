package com.misionsinfronteras.repository;


import com.misionsinfronteras.model.Idioma;
import com.misionsinfronteras.model.PaisIdioma;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PaisIdiomaRepository extends JpaRepository<PaisIdioma, Long> {

    @Query("""
        SELECT pi.idioma
        FROM PaisIdioma pi
        WHERE pi.pais.paisId = :paisId
    """)
    List<Idioma> findIdiomasByPaisId(@Param("paisId") Long paisId);

    List<PaisIdioma> findByPais_PaisId(Long paisId);

    boolean existsByPais_PaisIdAndIdioma_IdiomaId(
            Long paisId,
            Long idiomaId
    );





}
