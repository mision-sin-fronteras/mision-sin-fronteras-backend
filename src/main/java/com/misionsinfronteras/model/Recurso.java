package com.misionsinfronteras.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;


@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "RECURSO")
public class Recurso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "RECURSO_ID")
    private Long recursoId;

    @Column(name = "TITULO")
    private String titulo;

    @Column(name = "DESCRIPCION", columnDefinition = "TEXT")
    private String descripcion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "IDIOMA_ID")
    private Idioma idioma;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "TIPO_RECURSO_ID")
    private TipoRecurso tipoRecurso;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CATEGORIA_ID")
    private Categoria categoria;

    @Column(name = "URL_CONTENIDO")
    private String urlContenido;

    @Column(name = "URL_IMAGEN")
    private String urlImagen;

    @Column(name = "FUENTE")
    private String fuente;

    @Column(name = "REFERENCIA_EXTERNA")
    private String referenciaExterna;

    @Column(name = "LICENCIA")
    private String licencia;

    @Column(name = "PUBLICADO")
    private Boolean publicado;

    @Column(name = "FECHA_CREACION")
    private LocalDateTime fechaCreacion;

    @Enumerated(EnumType.STRING)
    @Column(name = "ESTADO", nullable = false)
    private EstadoRecurso estado = EstadoRecurso.BORRADOR;
}
