package com.misionsinfronteras.repository;

import com.misionsinfronteras.model.VersiculoResaltado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Repository
public interface VersiculoResaltadoRepository extends JpaRepository<VersiculoResaltado, Long> {

    List<VersiculoResaltado> findByUsuarioIdOrderByFechaResaltadoDesc(Long usuarioId);

    List<VersiculoResaltado> findByUsuarioIdAndLibroIdOrderByFechaResaltadoDesc(Long usuarioId, Long libroId);

    List<VersiculoResaltado> findByUsuarioIdAndLibroIdAndCapituloOrderByVersiculoInicio(
            Long usuarioId, Long libroId, Integer capitulo);

    Optional<VersiculoResaltado> findFirstByUsuarioIdAndLibroIdAndCapituloAndVersiculoInicio(
            Long usuarioId, Long libroId, Integer capitulo, Integer versiculoInicio);

    void deleteByUsuarioIdAndLibroIdAndCapituloAndVersiculoInicioIn(
            Long usuarioId, Long libroId, Integer capitulo, Collection<Integer> versiculos);

    Optional<VersiculoResaltado> findByIdAndUsuarioId(Long id, Long usuarioId);
}
