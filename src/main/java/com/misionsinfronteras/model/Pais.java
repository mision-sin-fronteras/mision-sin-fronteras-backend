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
@Table (name = "PAIS")
public class Pais {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "PAIS_ID")
    private Long paisId;

    @Column(name = "NOMBRE")
    private String nombre;

    @Column(name = "CODIGO_ISO")
    private String codigoIso;

    @Column(name = "CODIGO_ISO3")
    private String codigoIso3;

    @Column(name = "CODIGO_TELEFONO")
    private String codigoTelefono;

    @Column(name = "ACTIVO")
    private Boolean activo;

}
