package com.daiannysantana.apirestful.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.time.DayOfWeek;
import java.time.Year;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor
@Getter
@Setter
@ToString

@Entity
public class Turma {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String codigo;
    private Year ano;
    private Long periodo;
    private DayOfWeek diaDaSemana; //Assumindo que as aulas sejam somente 1 dia na semana
    private LocalTime horarioInicio;
    private LocalTime horarioFim;
    @ManyToOne
    private Disciplina disciplina;
    @ManyToOne
    private Professor professor;
    @JsonIgnore
    @OneToMany(mappedBy = "turma")
    private List<Inscricao> inscricoes;

    public Turma(String codigo, Year ano, Long periodo, DayOfWeek diaDaSemana, LocalTime horarioInicio,
                 LocalTime horarioFim, Disciplina disciplina, Professor professor) {
        this.codigo = codigo;
        this.ano = ano;
        this.periodo = periodo;
        this.diaDaSemana = diaDaSemana;
        this.horarioInicio = horarioInicio;
        this.horarioFim = horarioFim;
        this.disciplina = disciplina;
        this.professor = professor;
        this.inscricoes = new ArrayList<>();
    }
}
