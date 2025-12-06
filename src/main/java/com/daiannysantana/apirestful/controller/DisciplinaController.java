package com.daiannysantana.apirestful.controller;

import com.daiannysantana.apirestful.model.*;
import com.daiannysantana.apirestful.service.DisciplinaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
//@CrossOrigin("http://localhost:5173")
@RequestMapping("disciplinas")   // htttp://localhost:8080/disciplinas
public class DisciplinaController {

    private final DisciplinaService disciplinaService;

    // GET para http://localhost:8080/disciplinas
    @GetMapping
    public List<Disciplina> recuperarDisciplinas() {
        return disciplinaService.recuperarDisciplinas();
    }

    // GET para http://localhost:8080/disciplinas/1
    @GetMapping("{idDisciplina}")
    public ResponseEntity<Disciplina> recuperarDisciplinaPorId(@PathVariable("idDisciplina") Long id) {
        Disciplina disciplina = disciplinaService.recuperarDisciplinaPorId(id);
        return ResponseEntity
                .ok()
                .header("Content-type", "application/json")
                .body(disciplina);
    }

    // POST com body para http://localhost:8080/disciplinas
    @PostMapping
    public Disciplina cadastrarDisciplina(@RequestBody @Valid Disciplina disciplina) {
        return disciplinaService.cadastrarDisciplina(disciplina);
    }

    // DELETE para http://localhost:8080/disciplinas/1
    @DeleteMapping("{idDisciplina}")
    public ResponseEntity<Void> removerDisciplinaPorId(@PathVariable("idDisciplina") Long id) {
        disciplinaService.removerDisciplinaPorId(id);
        return ResponseEntity
                .ok()
                .build();
    }
}
