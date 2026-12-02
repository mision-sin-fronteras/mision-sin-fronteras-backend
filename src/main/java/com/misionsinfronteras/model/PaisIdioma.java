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
@Table(name = "PAIS_IDIOMA")
public class PaisIdioma {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "PAIS_IDIOMA_ID")
    private Long paisIdiomaId;

    @ManyToOne
    @JoinColumn(name = "PAIS_ID", referencedColumnName = "PAIS_ID")
    private Pais pais;

    @ManyToOne
    @JoinColumn(name = "IDIOMA_ID", referencedColumnName = "IDIOMA_ID")
    private Idioma idioma;

    @Column(name = "ES_OFICIAL")
    private Boolean esOficial;

    @Column(name = "ES_PRINCIPAL")
    private Boolean esPrincipal ;


}
