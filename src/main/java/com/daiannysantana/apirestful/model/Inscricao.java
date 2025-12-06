package com.daiannysantana.apirestful.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.LocalDate;

@NoArgsConstructor
@Getter
@Setter
@ToString

@Entity
public class Inscricao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate dataCadastro;
    @ManyToOne
    private Aluno aluno;
    @ManyToOne
    private Turma turma;
    private BigDecimal notaFinal;
    private BigDecimal notaVS;
    private Boolean presencaSuficiente;

    public Inscricao(LocalDate dataCadastro, Aluno aluno, Turma turma) {
        this.dataCadastro = dataCadastro;
        this.aluno = aluno;
        this.turma = turma;
        this.notaFinal = null;
        this.notaVS = null;
        this.presencaSuficiente = null;
    }
}
