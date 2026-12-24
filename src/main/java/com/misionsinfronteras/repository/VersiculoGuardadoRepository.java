package com.misionsinfronteras.repository;

import com.misionsinfronteras.model.VersiculoGuardado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface VersiculoGuardadoRepository extends JpaRepository<VersiculoGuardado, Long> {

    List<VersiculoGuardado> findByUsuarioIdOrderByFechaGuardadoDesc(Long usuarioId);

    List<VersiculoGuardado> findByUsuarioIdAndLibroIdOrderByFechaGuardadoDesc(Long usuarioId, Long libroId);

    List<VersiculoGuardado> findByUsuarioIdAndLibroIdAndCapituloOrderByVersiculoInicio(
            Long usuarioId, Long libroId, Integer capitulo);

    Optional<VersiculoGuardado> findByUsuarioIdAndTraduccionIdAndLibroIdAndCapituloAndVersiculoInicioAndVersiculoFin(
            Long usuarioId, Long traduccionId, Long libroId, Integer capitulo, Integer versiculoInicio, Integer versiculoFin);

    Optional<VersiculoGuardado> findByIdAndUsuarioId(Long id, Long usuarioId);
}
