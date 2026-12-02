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
@Table(name = "IDIOMA")
public class Idioma {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDIOMA_ID")
    private Long idiomaId;

    @Column(name = "NOMBRE", nullable = false, length = 100)
    private String nombre;

    @Column(name = "CODIGO_ISO", nullable = false, length = 10)
    private String codigoIso;

    @Column(name = "CODIGO_BCP47", length = 20)
    private String codigoBcp47;

    @Column(name = "NOMBRE_NATIVO", length = 100)
    private String nombreNativo;

    @Column(name = "ACTIVO", nullable = false)
    private Boolean activo = true;
}
