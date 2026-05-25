package com.exemplo.disciplinaservice.model;

import jakarta.persistence.*;

/**
 * Entidade Disciplina.
 * Referencia ao Curso via cursoId (ID apenas — sem @ManyToOne cross-service).
 */
@Entity
@Table(name = "disciplina")
public class Disciplina {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    // Referencia ao curso-service (apenas ID, sem acoplamento direto)
    private Long cursoId;

    private boolean ativo;

    public Disciplina() {}

    public Disciplina(String nome, Long cursoId, boolean ativo) {
        this.nome = nome;
        this.cursoId = cursoId;
        this.ativo = ativo;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public Long getCursoId() { return cursoId; }
    public void setCursoId(Long cursoId) { this.cursoId = cursoId; }
    public boolean isAtivo() { return ativo; }
    public void setAtivo(boolean ativo) { this.ativo = ativo; }
}
