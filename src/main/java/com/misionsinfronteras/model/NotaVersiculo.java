package com.misionsinfronteras.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
        name = "NOTA_VERSICULO",
        indexes = @Index(name = "IDX_NOTA_VERSICULO_LIBRO", columnList = "LIBRO_ID")
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class NotaVersiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "NOTA_ID", nullable = false, foreignKey = @ForeignKey(name = "FK_NOTA_VERSICULO_NOTA"))
    private NotaPersonal nota;

    @Column(name = "TRADUCCION_ID", nullable = false)
    private Long traduccionId;

    @Column(name = "LIBRO_ID", nullable = false)
    private Long libroId;

    @Column(name = "CAPITULO", nullable = false)
    private Integer capitulo;

    @Column(name = "VERSICULO_INICIO", nullable = false)
    private Integer versiculoInicio;

    @Column(name = "VERSICULO_FIN")
    private Integer versiculoFin;
}