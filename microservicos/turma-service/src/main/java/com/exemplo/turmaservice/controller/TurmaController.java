package com.exemplo.turmaservice.controller;

import com.exemplo.turmaservice.model.Turma;
import com.exemplo.turmaservice.service.TurmaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller REST — turma-service
 * Base URL: http://localhost:8086/api/turmas
 *
 *   GET    /api/turmas                       — lista todas
 *   GET    /api/turmas/{id}                  — busca por ID
 *   GET    /api/turmas/disciplina/{id}       — lista por disciplina
 *   GET    /api/turmas/professor/{id}        — lista por professor
 *   POST   /api/turmas                       — cria nova (201)
 *   PUT    /api/turmas/{id}                  — atualiza
 *   PATCH  /api/turmas/{id}/desativar        — soft delete
 *   DELETE /api/turmas/{id}                  — remove permanente
 */
@RestController
@RequestMapping("/api/turmas")
@CrossOrigin(origins = "*")
public class TurmaController {

    private final TurmaService service;

    public TurmaController(TurmaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Turma> listarTodas() {
        return service.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Turma> buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/disciplina/{disciplinaId}")
    public List<Turma> listarPorDisciplina(@PathVariable Long disciplinaId) {
        return service.listarPorDisciplina(disciplinaId);
    }

    @GetMapping("/professor/{professorId}")
    public List<Turma> listarPorProfessor(@PathVariable Long professorId) {
        return service.listarPorProfessor(professorId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Turma criar(@RequestBody Turma turma) {
        return service.salvar(turma);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Turma> atualizar(@PathVariable Long id, @RequestBody Turma turma) {
        try {
            return ResponseEntity.ok(service.atualizar(id, turma));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PatchMapping("/{id}/desativar")
    public ResponseEntity<Void> desativar(@PathVariable Long id) {
        try {
            service.desativar(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {
        service.excluir(id);
    }
}
