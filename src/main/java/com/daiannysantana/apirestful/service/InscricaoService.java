package com.daiannysantana.apirestful.service;

import com.daiannysantana.apirestful.exception.EntidadeNaoEncontradaException;
import com.daiannysantana.apirestful.model.Inscricao;
import com.daiannysantana.apirestful.repository.InscricaoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class InscricaoService {
    private final InscricaoRepository inscricaoRepository;

    public Inscricao cadastrarInscricao(Inscricao inscricao) {
        return inscricaoRepository.save(inscricao);
    }

    public void recuperarInscricaoPorId(Long id) {
        inscricaoRepository.recuperarInscricaoPorId(id)
                .orElseThrow(() -> new EntidadeNaoEncontradaException(
                        "Inscricao com id = " + id + " não encontrada."));
    }

    public void removerInscricaoPorId(Long id) {
        recuperarInscricaoPorId(id);
        inscricaoRepository.deleteById(id);
    }
}
