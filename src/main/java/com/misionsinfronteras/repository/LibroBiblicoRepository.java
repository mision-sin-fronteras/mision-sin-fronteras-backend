package com.misionsinfronteras.repository;

import com.misionsinfronteras.model.LibroBiblico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LibroBiblicoRepository extends JpaRepository<LibroBiblico, Long> {

    Optional<LibroBiblico> findByCodigo(String codigo);

    Optional<LibroBiblico> findTopByOrderByOrdenDesc();
}
