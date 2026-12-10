package com.misionsinfronteras.dto;

import com.misionsinfronteras.model.Categoria;
import com.misionsinfronteras.model.EstadoRecurso;
import com.misionsinfronteras.model.Idioma;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.time.LocalDateTime;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class RecursoDTO {

    private Long recursoId;

    private String titulo;

    private String descripcion;

    private Idioma idioma;

    private TipoRecursoDTO tipoRecurso;

    private Categoria categoria;

    private String urlContenido;

    private String urlImagen;

    private String fuente;

    private String referenciaExterna;

    private String licencia;

    private Boolean publicado;

    private LocalDateTime fechaCreacion;

    private EstadoRecurso estado;
}
