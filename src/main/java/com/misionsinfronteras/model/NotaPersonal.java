package com.misionsinfronteras.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(
        name = "NOTA_PERSONAL",
        indexes = @Index(name = "IDX_NOTA_USUARIO", columnList = "USUARIO_ID")
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class NotaPersonal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @Column(name = "USUARIO_ID", nullable = false)
    private Long usuarioId;

    @Column(name = "TITULO", length = 200)
    private String titulo;

    @Column(name = "CONTENIDO", nullable = false, columnDefinition = "TEXT")
    private String contenido;

    @Column(name = "ES_PRIVADA")
    private Boolean esPrivada = true;

    @CreationTimestamp
    @Column(name = "FECHA_CREACION", updatable = false)
    private LocalDateTime fechaCreacion;

    @UpdateTimestamp
    @Column(name = "FECHA_MODIFICACION")
    private LocalDateTime fechaModificacion;

    @OneToMany(mappedBy = "nota", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<NotaEtiqueta> etiquetas = new ArrayList<>();

    @OneToMany(mappedBy = "nota", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<NotaVersiculo> versiculos = new ArrayList<>();
}