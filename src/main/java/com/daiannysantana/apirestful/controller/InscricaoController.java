package com.daiannysantana.apirestful.controller;

import com.daiannysantana.apirestful.model.Aluno;
import com.daiannysantana.apirestful.model.Inscricao;
import com.daiannysantana.apirestful.model.InscricaoCriarDTO;
import com.daiannysantana.apirestful.model.Turma;
import com.daiannysantana.apirestful.service.AlunoService;
import com.daiannysantana.apirestful.service.InscricaoService;
import com.daiannysantana.apirestful.service.TurmaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
//@CrossOrigin("http://localhost:5173")
@RequestMapping("inscricoes")   // htttp://localhost:8080/inscricoes
public class InscricaoController {

    private final InscricaoService inscricaoService;
    private final AlunoService alunoService;
    private final TurmaService turmaService;

    // POST com body para http://localhost:8080/inscricoes
    @PostMapping
    public Inscricao cadastrarInscricao(@RequestBody @Valid InscricaoCriarDTO inscricaoCriarDTO) {
        Aluno aluno = alunoService.recuperarAlunoPorId(inscricaoCriarDTO.alunoId());
        Turma turma = turmaService.recuperarTurmaPorId(inscricaoCriarDTO.turmaId());
        Inscricao inscricao = new Inscricao(inscricaoCriarDTO.dataCadastro(), aluno, turma);
        return inscricaoService.cadastrarInscricao(inscricao);
    }

    // DELETE para http://localhost:8080/inscricoes/1
    @DeleteMapping("{idInscricao}")
    public ResponseEntity<Void> removerInscricaoPorId(@PathVariable("idInscricao") Long id) {
        inscricaoService.removerInscricaoPorId(id);
        return ResponseEntity
                .ok()
                .build();
    }
}
