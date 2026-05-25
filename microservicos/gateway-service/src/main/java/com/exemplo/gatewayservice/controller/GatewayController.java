package com.exemplo.gatewayservice.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Nivel 5 — API Gateway manual (Opcao B: Spring Boot + RestTemplate)
 *
 * Portaria unica do bairro de microservicos.
 * Recebe todas as requisicoes e roteia para o servico correto:
 *
 *   /gateway/matriculas/**  -> matricula-service :8081
 *   /gateway/pessoas/**     -> pessoa-service    :8082
 *   /gateway/cursos/**      -> curso-service     :8083
 *   /gateway/disciplinas/** -> disciplina-service:8084
 *   /gateway/professores/** -> professor-service :8085
 *   /gateway/turmas/**      -> turma-service     :8086
 *
 * Arquitetura:
 *   [ cliente ]
 *        |
 *        v
 *   [ gateway :8080 ]  <- porta unica exposta
 *        |    |    |    |    |    |
 *     :8081 :8082 :8083 :8084 :8085 :8086
 *
 * Nota: esta e a Opcao B (gateway didatico sem dependencias extras).
 * Em producao, use Spring Cloud Gateway (Opcao A) para recursos avancados
 * como load balancing, circuit breaker e rate limiting.
 */
@RestController
@RequestMapping("/gateway")
@CrossOrigin(origins = "*")
public class GatewayController {

    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${service.matricula.url:http://localhost:8081}")
    private String matriculaUrl;

    @Value("${service.pessoa.url:http://localhost:8082}")
    private String pessoaUrl;

    @Value("${service.curso.url:http://localhost:8083}")
    private String cursoUrl;

    @Value("${service.disciplina.url:http://localhost:8084}")
    private String disciplinaUrl;

    @Value("${service.professor.url:http://localhost:8085}")
    private String professorUrl;

    @Value("${service.turma.url:http://localhost:8086}")
    private String turmaUrl;

    // =========================================================================
    // Rota: /gateway/matriculas -> matricula-service :8081
    // =========================================================================

    @GetMapping("/matriculas")
    public ResponseEntity<String> listarMatriculas() {
        return proxy(matriculaUrl + "/api/matriculas");
    }

    @GetMapping("/matriculas/{id}")
    public ResponseEntity<String> buscarMatricula(@PathVariable Long id) {
        return proxy(matriculaUrl + "/api/matriculas/" + id);
    }

    @GetMapping("/matriculas/{id}/detalhada")
    public ResponseEntity<String> buscarMatriculaDetalhada(@PathVariable Long id) {
        return proxy(matriculaUrl + "/api/matriculas/" + id + "/detalhada");
    }

    // =========================================================================
    // Rota: /gateway/pessoas -> pessoa-service :8082
    // =========================================================================

    @GetMapping("/pessoas")
    public ResponseEntity<String> listarPessoas() {
        return proxy(pessoaUrl + "/api/pessoas");
    }

    @GetMapping("/pessoas/{id}")
    public ResponseEntity<String> buscarPessoa(@PathVariable Long id) {
        return proxy(pessoaUrl + "/api/pessoas/" + id);
    }

    // =========================================================================
    // Rota: /gateway/cursos -> curso-service :8083
    // =========================================================================

    @GetMapping("/cursos")
    public ResponseEntity<String> listarCursos() {
        return proxy(cursoUrl + "/api/cursos");
    }

    @GetMapping("/cursos/{id}")
    public ResponseEntity<String> buscarCurso(@PathVariable Long id) {
        return proxy(cursoUrl + "/api/cursos/" + id);
    }

    // =========================================================================
    // Rota: /gateway/disciplinas -> disciplina-service :8084
    // =========================================================================

    @GetMapping("/disciplinas")
    public ResponseEntity<String> listarDisciplinas() {
        return proxy(disciplinaUrl + "/api/disciplinas");
    }

    @GetMapping("/disciplinas/{id}")
    public ResponseEntity<String> buscarDisciplina(@PathVariable Long id) {
        return proxy(disciplinaUrl + "/api/disciplinas/" + id);
    }

    // =========================================================================
    // Rota: /gateway/professores -> professor-service :8085
    // =========================================================================

    @GetMapping("/professores")
    public ResponseEntity<String> listarProfessores() {
        return proxy(professorUrl + "/api/professores");
    }

    @GetMapping("/professores/{id}")
    public ResponseEntity<String> buscarProfessor(@PathVariable Long id) {
        return proxy(professorUrl + "/api/professores/" + id);
    }

    // =========================================================================
    // Rota: /gateway/turmas -> turma-service :8086
    // =========================================================================

    @GetMapping("/turmas")
    public ResponseEntity<String> listarTurmas() {
        return proxy(turmaUrl + "/api/turmas");
    }

    @GetMapping("/turmas/{id}")
    public ResponseEntity<String> buscarTurma(@PathVariable Long id) {
        return proxy(turmaUrl + "/api/turmas/" + id);
    }

    // =========================================================================
    // Status do gateway — lista todos os servicos e seus endpoints
    // =========================================================================

    @GetMapping("/status")
    public ResponseEntity<Map<String, Object>> status() {
        Map<String, Object> info = new LinkedHashMap<>();
        info.put("gateway", "online");
        info.put("timestamp", LocalDateTime.now().toString());

        Map<String, String> rotas = new LinkedHashMap<>();
        rotas.put("matriculas", matriculaUrl);
        rotas.put("pessoas", pessoaUrl);
        rotas.put("cursos", cursoUrl);
        rotas.put("disciplinas", disciplinaUrl);
        rotas.put("professores", professorUrl);
        rotas.put("turmas", turmaUrl);
        info.put("servicos", rotas);

        return ResponseEntity.ok(info);
    }

    // =========================================================================
    // Metodo auxiliar: encaminha a requisicao e trata fallback
    // =========================================================================

    /**
     * Encaminha um GET para o servico de destino.
     * Se o servico estiver indisponivel, retorna 503 com mensagem amigavel.
     */
    private ResponseEntity<String> proxy(String url) {
        try {
            return restTemplate.getForEntity(url, String.class);
        } catch (Exception e) {
            String mensagem = "{\"status\":503,\"mensagem\":\"Servico indisponivel: " +
                    e.getMessage() + "\",\"timestamp\":\"" + LocalDateTime.now() + "\"}";
            return ResponseEntity.status(503).body(mensagem);
        }
    }
}
