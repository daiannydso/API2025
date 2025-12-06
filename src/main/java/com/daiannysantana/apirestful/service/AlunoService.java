package com.daiannysantana.apirestful.service;

import com.daiannysantana.apirestful.exception.EntidadeNaoEncontradaException;
import com.daiannysantana.apirestful.model.Aluno;
import com.daiannysantana.apirestful.repository.AlunoRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class AlunoService {
    private final AlunoRepository alunoRepository;

    // Uso do findAll() pois no caso da classe Aluno não há retorno de nenhum proxy
    public List<Aluno> recuperarAlunos() {
        return alunoRepository.findAll();
    }

    public Aluno recuperarAlunoPorId(Long id) {
        return alunoRepository.recuperarAlunoPorId(id)
                .orElseThrow(() -> new EntidadeNaoEncontradaException(
                        "Aluno com id = " + id + " não encontrado."));
    }

    public Aluno cadastrarAluno(Aluno aluno) {
        return alunoRepository.save(aluno);
    }

    @Transactional
    public Aluno alterarAluno(Aluno aluno) {
        alunoRepository.recuperarAlunoPorIdComLock(aluno.getId())
                .orElseThrow(() -> new EntidadeNaoEncontradaException(
                        "Aluno com id = " + aluno.getId() + " não encontrado."));
        return alunoRepository.save(aluno);
    }

    public void removerAlunoPorId(Long id) {
        recuperarAlunoPorId(id);
        alunoRepository.deleteById(id);
    }
}
