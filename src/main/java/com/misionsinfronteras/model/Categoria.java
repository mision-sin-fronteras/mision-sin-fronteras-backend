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
@Table(name = "CATEGORIA")
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CATEGORIA_ID")
    private Long categoriaId;

    @Column(name = "NOMBRE")
    private String catNombre;

    @Column(name = "DESCRIPCION")
    private String catDescripcion;

    @Column(name = "ACTIVO")
    private Boolean catActivo;
}
