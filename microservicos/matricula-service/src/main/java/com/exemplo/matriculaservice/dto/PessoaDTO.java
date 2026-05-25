package com.exemplo.matriculaservice.dto;

/**
 * DTO minimo para deserializar a resposta do pessoa-service.
 * Usamos apenas o que precisamos — nome e id.
 */
public class PessoaDTO {
    private Long id;
    private String nome;

    public PessoaDTO() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
}
