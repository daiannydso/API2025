package com.daiannysantana.apirestful.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor
@Getter
@Setter
@ToString

@Entity
public class Professor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotEmpty(message = "O 'Nome' deve ser informado.")
    private String nome;

    private LocalDate dataNascimento;
    private LocalDate dataIngresso;

    @NotEmpty(message = "O 'Endereço' deve ser informado.")
    private String endereco;

    @NotEmpty(message = "O 'Telefone' deve ser informado.")
    private String telefone;
    private String email;
    @JsonIgnore
    @OneToMany(mappedBy = "professor")
    private List<Turma> turmas;

    public Professor(String nome, LocalDate dataNascimento, LocalDate dataIngresso, String endereco, String telefone, String email) {
        this.nome = nome;
        this.dataNascimento = dataNascimento;
        this.dataIngresso = dataIngresso;
        this.endereco = endereco;
        this.telefone = telefone;
        this.email = email;
        this.turmas = new ArrayList<>();
    }
}
