package com.misionsinfronteras.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "versiculo_guardado")
@Getter
@Setter
@NoArgsConstructor
public class VersiculoGuardado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "usuario_id", nullable = false)
    private Long usuarioId;          // LOGIN.ID_USER

    @Column(name = "traduccion_id", nullable = false)
    private Long traduccionId;       // TRADUCCION_BIBLICA.TRADUCCION_ID

    @Column(name = "libro_id", nullable = false)
    private Long libroId;            // libro_biblico.id

    @Column(name = "capitulo", nullable = false)
    private Integer capitulo;

    @Column(name = "versiculo_inicio", nullable = false)
    private Integer versiculoInicio;

    @Column(name = "versiculo_fin")
    private Integer versiculoFin;

    // La completa la base de datos (DEFAULT CURRENT_TIMESTAMP)
    @Column(name = "fecha_guardado", insertable = false, updatable = false)
    private LocalDateTime fechaGuardado;
}
