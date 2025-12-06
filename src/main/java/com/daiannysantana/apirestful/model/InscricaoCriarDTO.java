package com.daiannysantana.apirestful.model;

import java.time.LocalDate;

// DTO que será usado na criação de novas inscrições
// Queremos que o aluno e a turma sejam referenciados pelos seus ids no body da requisição
public record InscricaoCriarDTO(LocalDate dataCadastro, Long alunoId, Long turmaId) {
}
