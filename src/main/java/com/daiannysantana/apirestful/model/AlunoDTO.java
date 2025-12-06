package com.daiannysantana.apirestful.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

// DTO que será apresentado como resposta quando recuperarmos um aluno por id
// Apresentaremos também sua lista de inscrições, sem risco de recursão infinita
public record AlunoDTO(Long id, String nome, LocalDate dataNascimento, LocalDate dataMatricula, String curso, String endereco, String telefone,
                       String email, String cpf, List<InscricaoRespostaDTO> inscricoes) {

    // Construtor que recebe uma instância de Aluno, cria e retorna uma instância AlunoDTO
    public static AlunoDTO fromEntity(Aluno aluno) {

        // Transformação de List<Inscricao> para List<InscricaoRespostaDTO>
        List<InscricaoRespostaDTO> inscricoesDTO = new ArrayList<>();
        for (int i = 0; i < aluno.getInscricoes().size(); i++) {
            InscricaoRespostaDTO inscricaoRespostaDTO = InscricaoRespostaDTO.fromEntity(aluno.getInscricoes().get(i));
            inscricoesDTO.add(inscricaoRespostaDTO);
        }

        return new AlunoDTO(
                aluno.getId(),
                aluno.getNome(),
                aluno.getDataNascimento(),
                aluno.getDataMatricula(),
                aluno.getCurso(),
                aluno.getEndereco(),
                aluno.getTelefone(),
                aluno.getEmail(),
                aluno.getCpf(),
                inscricoesDTO
        );
    }
}
