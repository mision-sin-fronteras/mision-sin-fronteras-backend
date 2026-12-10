package com.misionsinfronteras.repository;

import com.misionsinfronteras.model.Idioma;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IdiomaRepository extends JpaRepository<Idioma, Long> {

    Optional<Idioma> findByCodigoIsoIgnoreCase(String codigoIso);

    boolean existsByCodigoIsoIgnoreCase(String codigoIso);

    Optional<Idioma> findFirstByNombreIgnoreCase(String nombre);
}