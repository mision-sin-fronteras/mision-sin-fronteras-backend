package com.misionsinfronteras.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "versiculo_resaltado")
@Getter
@Setter
@NoArgsConstructor
public class VersiculoResaltado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "usuario_id", nullable = false)
    private Long usuarioId;

    @Column(name = "traduccion_id", nullable = false)
    private Long traduccionId;

    @Column(name = "libro_id", nullable = false)
    private Long libroId;

    @Column(name = "capitulo", nullable = false)
    private Integer capitulo;

    @Column(name = "versiculo_inicio", nullable = false)
    private Integer versiculoInicio;

    @Column(name = "versiculo_fin")
    private Integer versiculoFin;

    @Column(name = "color", nullable = false, length = 20)
    private String color;

    @Column(name = "fecha_resaltado", insertable = false, updatable = false)
    private LocalDateTime fechaResaltado;
}
