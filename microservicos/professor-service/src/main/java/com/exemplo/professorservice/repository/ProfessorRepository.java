package com.exemplo.professorservice.repository;

import com.exemplo.professorservice.model.Professor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProfessorRepository extends JpaRepository<Professor, Long> {
    List<Professor> findByAtivo(boolean ativo);
    List<Professor> findByArea(String area);
}
