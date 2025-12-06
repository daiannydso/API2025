package com.daiannysantana.apirestful.repository;

import com.daiannysantana.apirestful.model.Inscricao;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface InscricaoRepository extends JpaRepository<Inscricao, Long> {

    @Query("select i from Inscricao i left outer join fetch i.aluno left outer join fetch i.turma where i.id = :id")
    Optional<Inscricao> recuperarInscricaoPorId(@Param("id") Long id);

    @Query("select i from Inscricao i left outer join fetch i.aluno left outer join fetch i.turma where i.turma.id = :id")
    List<Inscricao> recuperarInscricoesPorIdDeTurma(@Param("id") Long id);

    @Query (
            value = "select i from Inscricao i left outer join fetch i.aluno left outer join fetch i.turma where i.turma.id = :id",
            countQuery = "select count(i) from Inscricao i where i.turma.id = :id"
    )
    Page<Inscricao> recuperarInscricoesPorIdDeTurmaComPaginacao(@Param("id") Long id, Pageable pageable);
}
