package com.misionsinfronteras.repository;

import com.misionsinfronteras.model.TraduccionBiblica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface TraduccionBiblicaRepository extends JpaRepository<TraduccionBiblica, Long> {

    List<TraduccionBiblica> findByActivoTrue();

    List<TraduccionBiblica> findByIdioma_IdiomaId(Long idiomaId);

    Optional<TraduccionBiblica> findByAbreviatura(String abreviatura);

    boolean existsByIdioma_IdiomaIdAndAbreviatura(Long idiomaId, String abreviatura);

    Optional<TraduccionBiblica> findByCodigoExterno(String codigoExterno);

    boolean existsByCodigoExterno(String codigoExterno);


}
