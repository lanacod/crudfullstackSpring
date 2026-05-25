package com.exemplo.matriculaservice.dto;

/**
 * DTO minimo para deserializar a resposta do curso-service.
 * Usamos apenas o que precisamos — nome e id.
 */
public class CursoDTO {
    private Long id;
    private String nome;

    public CursoDTO() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
}
