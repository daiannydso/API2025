package com.daiannysantana.apirestful.repository;

import com.daiannysantana.apirestful.model.Professor;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface ProfessorRepository  extends JpaRepository<Professor, Long> {

    @Query("select p from Professor p where p.id = :id")
    Optional<Professor> recuperarProfessorPorId(@Param("id") Long id);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select p from Professor p where p.id = :id")
    Optional<Professor> recuperarProfessorPorIdComLock(@Param("id") Long id);
}
