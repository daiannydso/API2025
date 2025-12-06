package com.daiannysantana.apirestful.service;

import com.daiannysantana.apirestful.exception.EntidadeNaoEncontradaException;
import com.daiannysantana.apirestful.model.Professor;
import com.daiannysantana.apirestful.repository.ProfessorRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class ProfessorService {
    private final ProfessorRepository professorRepository;

    // Uso do findAll() pois no caso da classe Professor não há retorno de nenhum proxy
    public List<Professor> recuperarProfessores() {
        return professorRepository.findAll();
    }

    public Professor recuperarProfessorPorId(Long id) {
        return professorRepository.recuperarProfessorPorId(id)
                .orElseThrow(() -> new EntidadeNaoEncontradaException(
                        "Professor com id = " + id + " não encontrado."));
    }

    public Professor cadastrarProfessor(Professor professor) {
        return professorRepository.save(professor);
    }

    @Transactional
    public Professor alterarProfessor(Professor professor) {
        professorRepository.recuperarProfessorPorIdComLock(professor.getId())
                .orElseThrow(() -> new EntidadeNaoEncontradaException(
                        "Professor com id = " + professor.getId() + " não encontrado."));
        return professorRepository.save(professor);
    }

    public void removerProfessorPorId(Long id) {
        recuperarProfessorPorId(id);
        professorRepository.deleteById(id);
    }
}
