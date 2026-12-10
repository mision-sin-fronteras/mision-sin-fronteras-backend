package com.misionsinfronteras.repository;

import com.misionsinfronteras.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

    List<Categoria> findByCatActivoTrue();

    boolean existsByCatNombreIgnoreCase(String nombre);
}
