package com.daiannysantana.apirestful.model;

import java.math.BigDecimal;
import java.time.LocalDate;

// DTO que será usado na resposta quando recuperarmos um aluno por id
public record InscricaoRespostaDTO(Long id, LocalDate dataCadastro, TurmaRespostaDTO turma, BigDecimal notaFinal, BigDecimal notaVS,
                                   Boolean presencaSuficiente) {

    // Construtor que recebe uma instância de Inscricao, cria e retorna uma instância InscricaoRespostaDTO
    public static InscricaoRespostaDTO fromEntity(Inscricao inscricao) {
        return new InscricaoRespostaDTO(
                inscricao.getId(),
                inscricao.getDataCadastro(),
                TurmaRespostaDTO.fromEntity(inscricao.getTurma()),
                inscricao.getNotaFinal(),
                inscricao.getNotaVS(),
                inscricao.getPresencaSuficiente()
        );
    }
}
