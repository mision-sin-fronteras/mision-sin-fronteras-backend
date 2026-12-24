package com.misionsinfronteras.repository;

import com.misionsinfronteras.model.PreferenciasLectura;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PreferenciasLecturaRepository extends JpaRepository<PreferenciasLectura, Long> {

    Optional<PreferenciasLectura> findByUsuarioId(Long usuarioId);
}
