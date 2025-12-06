package com.daiannysantana.apirestful.controller;

import com.daiannysantana.apirestful.model.Professor;
import com.daiannysantana.apirestful.model.ProfessorDTO;
import com.daiannysantana.apirestful.service.ProfessorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
//@CrossOrigin("http://localhost:5173")
@RequestMapping("professores")   // htttp://localhost:8080/professores
public class ProfessorController {

    private final ProfessorService professorService;

    // GET para http://localhost:8080/professores
    @GetMapping
    public List<Professor> recuperarProfessores() {
        return professorService.recuperarProfessores();
    }

    // GET para http://localhost:8080/professores/1
    @GetMapping("{idProfessor}")
    public ResponseEntity<ProfessorDTO> recuperarProfessorPorId(@PathVariable("idProfessor") Long id) {
        Professor professor = professorService.recuperarProfessorPorId(id);
        ProfessorDTO professorDTO = ProfessorDTO.fromEntity(professor);
        return ResponseEntity
                .ok()
                .header("Content-type", "application/json")
                .body(professorDTO);
    }

    // POST com body para http://localhost:8080/professores
    @PostMapping
    public Professor cadastrarProfessor(@RequestBody @Valid Professor professor) {
        return professorService.cadastrarProfessor(professor);
    }

    // PUT com body para http://localhost:8080/professores/1
    @PutMapping("{idProfessor}")
    public Professor alterarProfessor(@RequestBody @Valid Professor professor, @PathVariable("idProfessor") Long id) {
        professor.setId(id);
        return professorService.alterarProfessor(professor);
    }

    // DELETE para http://localhost:8080/professores/1
    @DeleteMapping("{idProfessor}")
    public ResponseEntity<Void> removerProfessorPorId(@PathVariable("idProfessor") Long id) {
        professorService.removerProfessorPorId(id);
        return ResponseEntity
                .ok()
                .build();
    }
}
