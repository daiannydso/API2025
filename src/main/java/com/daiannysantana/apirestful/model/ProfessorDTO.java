package com.daiannysantana.apirestful.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

// DTO que será apresentado como resposta quando recuperarmos um professor por id
// Apresentaremos também sua lista de turmas, sem risco de recursão infinita
public record ProfessorDTO(Long id, String nome, LocalDate dataNascimento, LocalDate dataIngresso, String endereco, String telefone, String email,
                           List<TurmaRespostaDTO> turmas) {

    // Construtor que recebe uma instância de Professor, cria e retorna uma instância ProfessorDTO
    public static ProfessorDTO fromEntity(Professor professor) {

        // Transformação de List<Turma> para List<TurmaRespostaDTO>
        List<TurmaRespostaDTO> turmasDTO = new ArrayList<>();
        for (int i = 0; i < professor.getTurmas().size(); i++) {
            TurmaRespostaDTO turmaRespostaDTO = TurmaRespostaDTO.fromEntity(professor.getTurmas().get(i));
            turmasDTO.add(turmaRespostaDTO);
        }

        return new ProfessorDTO(
                professor.getId(),
                professor.getNome(),
                professor.getDataNascimento(),
                professor.getDataIngresso(),
                professor.getEndereco(),
                professor.getTelefone(),
                professor.getEmail(),
                turmasDTO
        );
    }
}
