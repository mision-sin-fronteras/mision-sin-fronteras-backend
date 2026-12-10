
package com.misionsinfronteras.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "API_CONFIGURACION")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ApiConfiguracion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "API_CONFIGURACION_ID")
    private Long apiConfiguracionId;

    @Column(name = "NOMBRE")
    private String nombre;

    @Column(name = "PROVEEDOR")
    private String proveedor;

    @Column(name = "BASE_URL")
    private String baseUrl;

    @Column(name = "ENDPOINT")
    private String endpoint;

    @Column(name = "ACTIVA")
    private Boolean activa = true;

    @Column(name = "PRIORIDAD")
    private Integer prioridad = 1;

    @Column(name = "FECHA_MODIFICACION")
    private LocalDateTime fechaModificacion;
}
