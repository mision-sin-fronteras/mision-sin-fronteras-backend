
package com.misionsinfronteras.repository;

import com.misionsinfronteras.model.ApiConfiguracion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ApiConfiguracionRepository
        extends JpaRepository<ApiConfiguracion, Long> {

    Optional<ApiConfiguracion>
    findFirstByNombreAndActivaTrueOrderByPrioridadAsc(String nombre);
}
