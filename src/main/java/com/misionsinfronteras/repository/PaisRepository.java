package com.misionsinfronteras.repository;

import com.misionsinfronteras.model.Pais;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PaisRepository extends JpaRepository<Pais, Long> {

    boolean existsByCodigoIso(String codigoIso);
    Optional<Pais> findByCodigoIsoIgnoreCase(String codigoIso);
}
