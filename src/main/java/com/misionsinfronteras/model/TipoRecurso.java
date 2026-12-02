package com.misionsinfronteras.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "TIPO_RECURSO")
public class TipoRecurso {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "TIPO_RECURSO_ID")
    private Long tipoRecursoId;

    @Column(name = "NOMBRE")
    private String tipoNombre;

    @Column(name = "DESCRIPCION")
    private String tipoDescripcion;

    @Column(name = "ACTIVO")
    private Boolean tipoActivo;
}
