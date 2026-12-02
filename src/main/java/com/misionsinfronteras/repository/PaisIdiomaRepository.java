package com.misionsinfronteras.repository;


import com.misionsinfronteras.model.PaisIdioma;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaisIdiomaRepository extends JpaRepository<PaisIdioma, Long> {
}
