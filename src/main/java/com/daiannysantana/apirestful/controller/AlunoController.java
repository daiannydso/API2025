package com.daiannysantana.apirestful.controller;

import com.daiannysantana.apirestful.model.Aluno;
import com.daiannysantana.apirestful.model.AlunoDTO;
import com.daiannysantana.apirestful.service.AlunoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
//@CrossOrigin("http://localhost:5173")
@RequestMapping("alunos")   // htttp://localhost:8080/alunos
public class AlunoController {

    private final AlunoService alunoService;

    // GET para http://localhost:8080/alunos
    @GetMapping
    public List<Aluno> recuperarAlunos() {
        return alunoService.recuperarAlunos();
    }

    // GET para http://localhost:8080/alunos/1
    @GetMapping("{idAluno}")
    public ResponseEntity<AlunoDTO> recuperarAlunoPorId(@PathVariable("idAluno") Long id) {
        Aluno aluno = alunoService.recuperarAlunoPorId(id);
        AlunoDTO alunoDTO = AlunoDTO.fromEntity(aluno);
        return ResponseEntity
                .ok()
                .header("Content-type", "application/json")
                .body(alunoDTO);
    }

    // POST com body para http://localhost:8080/alunos
    @PostMapping
    public Aluno cadastrarAluno(@RequestBody @Valid Aluno aluno) {
        return alunoService.cadastrarAluno(aluno);
    }

    // PUT com body para http://localhost:8080/alunos/1
    @PutMapping("{idAluno}")
    public Aluno alterarAluno(@RequestBody @Valid Aluno aluno, @PathVariable("idAluno") Long id) {
        aluno.setId(id);
        return alunoService.alterarAluno(aluno);
    }

    // DELETE para http://localhost:8080/alunos/1
    @DeleteMapping("{idAluno}")
    public ResponseEntity<Void> removerAlunoPorId(@PathVariable("idAluno") Long id) {
        alunoService.removerAlunoPorId(id);
        return ResponseEntity
                .ok()
                .build();
    }
}