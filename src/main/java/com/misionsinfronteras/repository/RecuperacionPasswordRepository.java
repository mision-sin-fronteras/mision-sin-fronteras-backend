
package com.misionsinfronteras.repository;

import com.misionsinfronteras.model.RecuperacionPassword;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RecuperacionPasswordRepository
        extends JpaRepository<RecuperacionPassword, Long> {

    Optional<RecuperacionPassword> findByTokenHash(String tokenHash);

    List<RecuperacionPassword> findByUsuario_IdUserAndFechaUsoIsNull(Long idUser);
}
