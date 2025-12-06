package com.daiannysantana.apirestful.service;
import com.daiannysantana.apirestful.exception.EntidadeNaoEncontradaException;
import com.daiannysantana.apirestful.model.Inscricao;
import com.daiannysantana.apirestful.model.Disciplina;
import com.daiannysantana.apirestful.model.Professor;
import com.daiannysantana.apirestful.model.Turma;
import com.daiannysantana.apirestful.repository.DisciplinaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
@RequiredArgsConstructor
@Service
public class DisciplinaService {
    private final DisciplinaRepository disciplinaRepository;

    // Uso do findAll() pois no caso da classe Disciplina não há retorno de nenhum proxy
    public List<Disciplina> recuperarDisciplinas() {
        return disciplinaRepository.findAll();
    }

    public Disciplina cadastrarDisciplina(Disciplina disciplina) {
        return disciplinaRepository.save(disciplina);
    }
    public Disciplina recuperarDisciplinaPorId(Long id) {
        return disciplinaRepository.recuperarDisciplinaPorId(id)
                .orElseThrow(() -> new EntidadeNaoEncontradaException(
                        "Disciplina com id = " + id + " não encontrada."));
    }
    public void removerDisciplinaPorId(Long id) {
        recuperarDisciplinaPorId(id);
        disciplinaRepository.deleteById(id);
    }
}