package com.daiannysantana.apirestful.repository;

import com.daiannysantana.apirestful.model.Disciplina;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface DisciplinaRepository extends JpaRepository<Disciplina, Long> {

    @Query("select d from Disciplina d where d.id = :id")
    Optional<Disciplina> recuperarDisciplinaPorId(@Param("id") Long id);
}
