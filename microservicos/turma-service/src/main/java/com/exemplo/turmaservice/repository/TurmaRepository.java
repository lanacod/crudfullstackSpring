package com.exemplo.turmaservice.repository;

import com.exemplo.turmaservice.model.Turma;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TurmaRepository extends JpaRepository<Turma, Long> {
    List<Turma> findByDisciplinaId(Long disciplinaId);
    List<Turma> findByProfessorId(Long professorId);
    List<Turma> findByAtivo(boolean ativo);
    List<Turma> findByAno(int ano);
}
