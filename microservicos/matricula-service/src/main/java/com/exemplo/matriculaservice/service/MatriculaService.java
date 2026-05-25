package com.exemplo.matriculaservice.service;

import com.exemplo.matriculaservice.dto.CursoDTO;
import com.exemplo.matriculaservice.dto.MatriculaDetalhadaDTO;
import com.exemplo.matriculaservice.dto.PessoaDTO;
import com.exemplo.matriculaservice.model.Matricula;
import com.exemplo.matriculaservice.repository.MatriculaRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;

/**
 * Camada de negocio do microservico de Matriculas.
 *
 * Nivel 2: buscarDetalhada() chama pessoa-service e curso-service via HTTP.
 * Nivel 3.2: fallback — se o servico vizinho estiver fora, retorna "indisponivel"
 *            em vez de propagar o erro para o cliente.
 */
@Service
public class MatriculaService {

    private final MatriculaRepository repository;
    private final RestTemplate restTemplate;

    // URLs configuradas em application.properties (ou via variavel de ambiente no Docker)
    @Value("${service.pessoa.url:http://localhost:8082}")
    private String pessoaServiceUrl;

    @Value("${service.curso.url:http://localhost:8083}")
    private String cursoServiceUrl;

    public MatriculaService(MatriculaRepository repository, RestTemplate restTemplate) {
        this.repository = repository;
        this.restTemplate = restTemplate;
    }

    public List<Matricula> listarTodas() {
        return repository.findAll();
    }

    public Optional<Matricula> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public List<Matricula> listarPorPessoa(Long pessoaId) {
        return repository.findByPessoaId(pessoaId);
    }

    public List<Matricula> listarPorCurso(Long cursoId) {
        return repository.findByCursoId(cursoId);
    }

    public Matricula salvar(Matricula matricula) {
        return repository.save(matricula);
    }

    public Matricula atualizar(Long id, Matricula dados) {
        Matricula existente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Matricula nao encontrada: " + id));
        existente.setPessoaId(dados.getPessoaId());
        existente.setCursoId(dados.getCursoId());
        existente.setDataMatricula(dados.getDataMatricula());
        existente.setAtivo(dados.isAtivo());
        return repository.save(existente);
    }

    public void desativar(Long id) {
        Matricula existente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Matricula nao encontrada: " + id));
        existente.setAtivo(false);
        repository.save(existente);
    }

    public void excluir(Long id) {
        repository.deleteById(id);
    }

    // =========================================================================
    // Nivel 2 — Comunicacao entre servicos
    // =========================================================================

    /**
     * Busca a matricula pelo ID e enriquece a resposta com nome da Pessoa e
     * nome do Curso, obtidos via chamadas HTTP para os respectivos microservicos.
     *
     * Nivel 3.2 — Fallback: se pessoa-service ou curso-service estiver fora do ar,
     * o campo correspondente recebe "indisponivel" — o matricula-service nao cai junto.
     */
    public MatriculaDetalhadaDTO buscarDetalhada(Long id) {
        Matricula matricula = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Matricula nao encontrada: " + id));

        MatriculaDetalhadaDTO dto = new MatriculaDetalhadaDTO();
        dto.setId(matricula.getId());
        dto.setPessoaId(matricula.getPessoaId());
        dto.setCursoId(matricula.getCursoId());
        dto.setDataMatricula(matricula.getDataMatricula());
        dto.setAtivo(matricula.isAtivo());

        // Nivel 3.2 — Busca nome da Pessoa com fallback
        dto.setNomePessoa(buscarNomePessoa(matricula.getPessoaId()));

        // Nivel 3.2 — Busca nome do Curso com fallback
        dto.setNomeCurso(buscarNomeCurso(matricula.getCursoId()));

        return dto;
    }

    /**
     * Chama o pessoa-service para obter o nome da pessoa pelo ID.
     * Se o servico estiver fora do ar, retorna "indisponivel" (fallback).
     */
    private String buscarNomePessoa(Long pessoaId) {
        try {
            String url = pessoaServiceUrl + "/api/pessoas/" + pessoaId;
            PessoaDTO pessoa = restTemplate.getForObject(url, PessoaDTO.class);
            return (pessoa != null && pessoa.getNome() != null) ? pessoa.getNome() : "indisponivel";
        } catch (Exception e) {
            // Nivel 3.2 — Fallback: servico fora do ar nao derruba este servico
            System.out.println("⚠️  [matricula-service] pessoa-service indisponivel: " + e.getMessage());
            return "indisponivel";
        }
    }

    /**
     * Chama o curso-service para obter o nome do curso pelo ID.
     * Se o servico estiver fora do ar, retorna "indisponivel" (fallback).
     */
    private String buscarNomeCurso(Long cursoId) {
        try {
            String url = cursoServiceUrl + "/api/cursos/" + cursoId;
            CursoDTO curso = restTemplate.getForObject(url, CursoDTO.class);
            return (curso != null && curso.getNome() != null) ? curso.getNome() : "indisponivel";
        } catch (Exception e) {
            // Nivel 3.2 — Fallback: servico fora do ar nao derruba este servico
            System.out.println("⚠️  [matricula-service] curso-service indisponivel: " + e.getMessage());
            return "indisponivel";
        }
    }
}
