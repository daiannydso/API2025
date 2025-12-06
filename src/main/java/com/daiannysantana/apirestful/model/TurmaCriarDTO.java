package com.daiannysantana.apirestful.model;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.time.Year;

// DTO que será usado na criação de novas turmas
// Queremos que o professor seja referenciado pelo seu id no body da requisição
public record TurmaCriarDTO(String codigo, Year ano, Long periodo, DayOfWeek diaDaSemana, LocalTime horarioInicio,
                            LocalTime horarioFim, Long disciplinaId, Long professorId) {
}
