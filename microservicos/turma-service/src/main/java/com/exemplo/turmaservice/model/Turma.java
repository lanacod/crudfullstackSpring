package com.exemplo.turmaservice.model;

import jakarta.persistence.*;

/**
 * Entidade Turma.
 * Referencia Disciplina e Professor via IDs — sem acoplamento cross-service.
 */
@Entity
@Table(name = "turma")
public class Turma {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    // Referencia ao disciplina-service (apenas ID)
    private Long disciplinaId;

    // Referencia ao professor-service (apenas ID)
    private Long professorId;

    private int ano;
    private boolean ativo;

    public Turma() {}

    public Turma(String nome, Long disciplinaId, Long professorId, int ano, boolean ativo) {
        this.nome = nome;
        this.disciplinaId = disciplinaId;
        this.professorId = professorId;
        this.ano = ano;
        this.ativo = ativo;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public Long getDisciplinaId() { return disciplinaId; }
    public void setDisciplinaId(Long disciplinaId) { this.disciplinaId = disciplinaId; }
    public Long getProfessorId() { return professorId; }
    public void setProfessorId(Long professorId) { this.professorId = professorId; }
    public int getAno() { return ano; }
    public void setAno(int ano) { this.ano = ano; }
    public boolean isAtivo() { return ativo; }
    public void setAtivo(boolean ativo) { this.ativo = ativo; }
}
