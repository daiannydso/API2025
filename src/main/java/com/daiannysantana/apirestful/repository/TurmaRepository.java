package com.daiannysantana.apirestful.repository;

import com.daiannysantana.apirestful.model.Turma;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface TurmaRepository  extends JpaRepository<Turma, Long> {

    @Query("select t from Turma t left outer join fetch t.professor left outer join fetch t.disciplina order by t.id") // fetch importante; sem ele Produto seria retornado com proxy para Categoria (seria ineficiente)
    List<Turma> recuperarTurmas();

    @Query ("select t from Turma t " +
            //"left outer join fetch t.professor " +
            //"left outer join fetch t.disciplina " +
            "where t.codigo like :codigo " +
            "order by t.id"
    )
    List<Turma> recuperarTurmasPorCodigo(@Param("codigo") String codigo);

    @Query("select t from Turma t left outer join fetch t.professor left outer join fetch t.disciplina where t.id = :id")
    Optional<Turma> recuperarTurmaPorId(@Param("id") Long id);
}
