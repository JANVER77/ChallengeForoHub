package com.alura.ChallengeForoHub.models;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "curso")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Curso {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String categoria;

    @OneToMany(mappedBy = "curso")
    private List<Topico> Topicos;
    public Curso(String nombre, String categoria) {
        this.nombre = nombre;
        this.categoria = categoria;
    }


}
