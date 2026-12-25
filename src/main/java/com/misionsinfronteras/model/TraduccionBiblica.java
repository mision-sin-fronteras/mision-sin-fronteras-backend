package com.misionsinfronteras.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Table(name = "TRADUCCION_BIBLICA")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TraduccionBiblica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "TRADUCCION_ID")
    private Long traduccionId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "IDIOMA_ID")
    private Idioma idioma;

    @Column(name = "NOMBRE")
    private String nombre;

    @Column(name = "ABREVIATURA")
    private String abreviatura;

    @Column(name = "DESCRIPCION")
    private String descripcion;

    @Column(name = "PROVEEDOR")
    private String proveedor;

    @Column(name = "CODIGO_EXTERNO")
    private String codigoExterno;

    @Column(name = "URL_FUENTE")
    private String urlFuente;

    @Column(name = "LICENCIA",  columnDefinition = "TEXT")
    private String licencia;

    @Column(name = "ACTIVO")
    private Boolean activo ;
}
