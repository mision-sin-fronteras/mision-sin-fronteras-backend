package com.misionsinfronteras.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "preferencias_lectura")
@Getter
@Setter
@NoArgsConstructor
public class PreferenciasLectura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "usuario_id", nullable = false, unique = true)
    private Long usuarioId;

    @Column(name = "color_resaltado", length = 20)
    private String colorResaltado = "#B388E3";

    @Column(name = "color_palabras_jesus", length = 20)
    private String colorPalabrasJesus = "#E57373";

    @Column(name = "palabras_jesus_activadas")
    private Boolean palabrasJesusActivadas = false;

    @Column(name = "tamano_letra")
    private Integer tamanoLetra = 18;

    @Column(name = "interlineado", precision = 3, scale = 2)
    private BigDecimal interlineado = new BigDecimal("1.60");

    @Column(name = "version_predeterminada_id")
    private Long versionPredeterminadaId;

    @Column(name = "notas_pie_pagina")
    private Boolean notasPiePagina = true;

    @Column(name = "barra_audio")
    private Boolean barraAudio = true;
}
