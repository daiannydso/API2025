package com.daiannysantana.apirestful.service;

import com.daiannysantana.apirestful.exception.EntidadeNaoEncontradaException;
import com.daiannysantana.apirestful.model.Inscricao;
import com.daiannysantana.apirestful.model.Turma;
import com.daiannysantana.apirestful.repository.InscricaoRepository;
import com.daiannysantana.apirestful.repository.TurmaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

@RequiredArgsConstructor
@Service
public class TurmaService {
    private final TurmaRepository turmaRepository;
    private final InscricaoRepository inscricaoRepository;

    public List<Turma> recuperarTurmas() {
        return turmaRepository.recuperarTurmas();
    }

    public List<Turma> recuperarTurmasPorCodigo(String codigo) {
        return turmaRepository.recuperarTurmasPorCodigo("%" + codigo + "%");
    }

    public Turma recuperarTurmaPorId(Long id) {
        return turmaRepository.recuperarTurmaPorId(id)
                .orElseThrow(() -> new EntidadeNaoEncontradaException(
                        "Turma com id = " + id + " não encontrada."));
    }

    public List<Inscricao> recuperarInscricoesPorIdDeTurma(Long id) {
        return inscricaoRepository.recuperarInscricoesPorIdDeTurma(id);
    }

    public Page<Inscricao> recuperarInscricoesPorIdDeTurmaComPaginacao(Long id, Pageable pageable) {
        return inscricaoRepository.recuperarInscricoesPorIdDeTurmaComPaginacao(id, pageable);
    }

    public Turma cadastrarTurma(Turma turma) {
        return turmaRepository.save(turma);
    }

    public void removerTurmaPorId(Long id) {
        recuperarTurmaPorId(id);
        turmaRepository.deleteById(id);
    }
}
