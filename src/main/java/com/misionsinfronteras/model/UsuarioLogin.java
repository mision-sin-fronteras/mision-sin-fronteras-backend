package com.misionsinfronteras.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Table(name ="LOGIN")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
public class UsuarioLogin {

    @Id
    @Column(name = "ID_USER")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idUser;
    @Column(name = "USERNAME")
    private String userName;
    @Column(name = "PASSWORD")
    private String password;
    @Column(name = "ROL")
    private String rol;
    @Column(name = "EMAIL", length = 254, nullable = true)
    private String email;
}
