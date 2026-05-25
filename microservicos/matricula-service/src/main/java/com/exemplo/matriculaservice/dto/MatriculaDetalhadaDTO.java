package com.exemplo.matriculaservice.dto;

/**
 * Nivel 2 — DTO de resposta enriquecida.
 *
 * Retornado por GET /api/matriculas/{id}/detalhada
 * Combina dados da matricula com nome da Pessoa e nome do Curso,
 * buscados nos respectivos microservicos via HTTP REST.
 *
 * Exemplo de resposta:
 * {
 *   "id": 1,
 *   "pessoaId": 1,
 *   "nomePessoa": "Ana Silva",       <- buscado do pessoa-service :8082
 *   "cursoId": 1,
 *   "nomeCurso": "Engenharia de Software", <- buscado do curso-service :8083
 *   "dataMatricula": "2024-01-10",
 *   "ativo": true
 * }
 */
public class MatriculaDetalhadaDTO {
    private Long id;
    private Long pessoaId;
    private String nomePessoa;
    private Long cursoId;
    private String nomeCurso;
    private String dataMatricula;
    private boolean ativo;

    public MatriculaDetalhadaDTO() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getPessoaId() { return pessoaId; }
    public void setPessoaId(Long pessoaId) { this.pessoaId = pessoaId; }
    public String getNomePessoa() { return nomePessoa; }
    public void setNomePessoa(String nomePessoa) { this.nomePessoa = nomePessoa; }
    public Long getCursoId() { return cursoId; }
    public void setCursoId(Long cursoId) { this.cursoId = cursoId; }
    public String getNomeCurso() { return nomeCurso; }
    public void setNomeCurso(String nomeCurso) { this.nomeCurso = nomeCurso; }
    public String getDataMatricula() { return dataMatricula; }
    public void setDataMatricula(String dataMatricula) { this.dataMatricula = dataMatricula; }
    public boolean isAtivo() { return ativo; }
    public void setAtivo(boolean ativo) { this.ativo = ativo; }
}
