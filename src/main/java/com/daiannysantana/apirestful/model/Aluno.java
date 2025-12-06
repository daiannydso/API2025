package com.daiannysantana.apirestful.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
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
public class Aluno {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotEmpty(message = "O 'Nome' deve ser informado.")
    private String nome;
    private LocalDate dataNascimento;
    private LocalDate dataMatricula;

    @NotEmpty(message = "O 'Curso' deve ser informado.")
    private String curso;

    @NotEmpty(message = "O 'Endereço' deve ser informado.")
    private String endereco;

    @NotEmpty(message = "O 'Telefone' deve ser informado.")
    private String telefone;
    private String email;

    @NotEmpty(message = "O 'CPF' deve ser informado.")
    private String cpf;
    @JsonIgnore
    @OneToMany(mappedBy = "aluno")
    private List<Inscricao> inscricoes;

    public Aluno(String nome, LocalDate dataNascimento, LocalDate dataMatricula, String curso, String endereco, String telefone, String email, String cpf) {
        this.nome = nome;
        this.dataNascimento = dataNascimento;
        this.dataMatricula = dataMatricula;
        this.curso = curso;
        this.endereco = endereco;
        this.telefone = telefone;
        this.email = email;
        this.cpf = cpf;
        this.inscricoes = new ArrayList<>();
    }
}
