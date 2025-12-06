package com.daiannysantana.apirestful.controller;

import com.daiannysantana.apirestful.model.*;
import com.daiannysantana.apirestful.service.DisciplinaService;
import com.daiannysantana.apirestful.service.ProfessorService;
import com.daiannysantana.apirestful.service.TurmaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.List;

@RequiredArgsConstructor
@RestController
//@CrossOrigin("http://localhost:5173")
@RequestMapping("turmas")   // htttp://localhost:8080/turmas
public class TurmaController {

    private final TurmaService turmaService;
    private final ProfessorService professorService;
    private final DisciplinaService disciplinaService;

    // GET para http://localhost:8080/turmas
    @GetMapping
    public List<Turma> recuperarTurmas() {
        return turmaService.recuperarTurmas();
    }

    // GET para http://localhost:8080/turmas/?nome=
    @GetMapping("/")
    public List<Turma> recuperarTurmasPorCodigo(
            @RequestParam(name = "codigo", defaultValue = "") String codigo
    ) {
        return turmaService.recuperarTurmasPorCodigo(codigo);
    }

    // GET para http://localhost:8080/turmas/1
    @GetMapping("{idTurma}")
    public ResponseEntity<Turma> recuperarTurmaPorId(@PathVariable("idTurma") Long id) {
        Turma turma = turmaService.recuperarTurmaPorId(id);
        return ResponseEntity
                .ok()
                .header("Content-type", "application/json")
                .body(turma);
    }

    // GET para http://localhost:8080/turmas/1/inscricoes
    @GetMapping("{idTurma}/inscricoes")
    public List<Inscricao> recuperarInscricoesPorIdDeTurma(@PathVariable("idTurma") Long id) {
        return turmaService.recuperarInscricoesPorIdDeTurma(id);
    }

    // GET para http://localhost:8080/turmas/1/inscricoes/paginacao?pagina=0&tamanho=5
    @GetMapping("{idTurma}/inscricoes/paginacao")
    public ResultadoPaginado<Inscricao> recuperarInscricoesPorIdDeTurmaComPaginacao(
            @PathVariable("idTurma") Long id,
            @RequestParam(name = "pagina", defaultValue = "0") int pagina,
            @RequestParam(name = "tamanho", defaultValue = "5") int tamanho
    ) {
        Pageable pageable = PageRequest.of(pagina, tamanho);
        Page<Inscricao> page = turmaService.recuperarInscricoesPorIdDeTurmaComPaginacao(id, pageable);
        return new ResultadoPaginado<Inscricao>(
                page.getTotalElements(),
                page.getTotalPages(),
                page.getNumber(),
                page.getContent());
    }

    // POST com body para http://localhost:8080/turmas
    @PostMapping
    public Turma cadastrarTurma(@RequestBody @Valid TurmaCriarDTO turmaCriarDTO) {
        Professor professor = professorService.recuperarProfessorPorId(turmaCriarDTO.professorId());
        Disciplina disciplina = disciplinaService.recuperarDisciplinaPorId(turmaCriarDTO.disciplinaId());
        Turma turma = new Turma(turmaCriarDTO.codigo(), turmaCriarDTO.ano(), turmaCriarDTO.periodo(),
                turmaCriarDTO.diaDaSemana(), turmaCriarDTO.horarioInicio(), turmaCriarDTO.horarioFim(), disciplina, professor);
        return turmaService.cadastrarTurma(turma);
    }

    // DELETE para http://localhost:8080/turmas/1
    @DeleteMapping("{idTurma}")
    public ResponseEntity<Void> removerTurmaPorId(@PathVariable("idTurma") Long id) {
        turmaService.removerTurmaPorId(id);
        return ResponseEntity
                .ok()
                .build();
    }
}
