package com.misionsinfronteras.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "perfil_usuario")
@Getter
@Setter
@NoArgsConstructor
public class PerfilUsuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "usuario_id", nullable = false, unique = true)
    private Long usuarioId;

    @Column(name = "foto_perfil", length = 500)
    private String fotoPerfil;

    @Column(name = "biografia", columnDefinition = "TEXT")
    private String biografia;

    @Column(name = "nombre_publico", length = 150)
    private String nombrePublico;

    @Column(name = "fecha_nacimiento")
    private LocalDate fechaNacimiento;
}
