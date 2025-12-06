package com.daiannysantana.apirestful.model;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.time.Year;

// DTO que será usado na resposta quando recuperarmos um professor por id
public record TurmaRespostaDTO(Long id, String codigoTurma, String codigoDisciplina, String nome, Year ano, Long periodo, Long cargaHoraria, DayOfWeek diaDaSemana,
                               LocalTime horarioInicio, LocalTime horarioFim) {

    // Construtor que recebe uma instância de Turma, cria e retorna uma instância TurmaRespostaDTO
    public static TurmaRespostaDTO fromEntity(Turma turma) {
        Disciplina disciplina = turma.getDisciplina();

        return new TurmaRespostaDTO(
                turma.getId(),
                turma.getCodigo(),
                disciplina.getCodigo(),
                disciplina.getNome(),
                turma.getAno(),
                turma.getPeriodo(),
                disciplina.getCargaHoraria(),
                turma.getDiaDaSemana(),
                turma.getHorarioInicio(),
                turma.getHorarioFim());
    }
}
