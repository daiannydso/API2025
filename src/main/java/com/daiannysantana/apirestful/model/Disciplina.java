package com.daiannysantana.apirestful.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor
@Getter
@Setter
@ToString

@Entity
public class Disciplina {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotEmpty(message = "O 'Código' deve ser informado.")
    private String codigo;
    private String nome;
    private Long cargaHoraria;
    @JsonIgnore
    @OneToMany(mappedBy = "disciplina")
    private List<Turma> turmas;

    public Disciplina(String codigo, String nome, Long cargaHoraria) {
        this.codigo = codigo;
        this.nome = nome;
        this.cargaHoraria = cargaHoraria;
        this.turmas = new ArrayList<>();
    }
}
