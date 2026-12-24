package com.misionsinfronteras.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
        name = "NOTA_ETIQUETA",
        uniqueConstraints = @UniqueConstraint(
                name = "UK_NOTA_ETIQUETA",
                columnNames = {"NOTA_ID", "ETIQUETA_ID"}
        )
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class NotaEtiqueta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "NOTA_ID", nullable = false, foreignKey = @ForeignKey(name = "FK_NOTA_ETIQUETA_NOTA"))
    private NotaPersonal nota;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "ETIQUETA_ID", nullable = false, foreignKey = @ForeignKey(name = "FK_NOTA_ETIQUETA_ETIQUETA"))
    private Etiqueta etiqueta;
}