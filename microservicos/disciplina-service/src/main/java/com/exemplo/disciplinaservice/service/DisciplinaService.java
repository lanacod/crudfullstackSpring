package com.exemplo.disciplinaservice.service;

import com.exemplo.disciplinaservice.model.Disciplina;
import com.exemplo.disciplinaservice.repository.DisciplinaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DisciplinaService {

    private final DisciplinaRepository repository;

    public DisciplinaService(DisciplinaRepository repository) {
        this.repository = repository;
    }

    public List<Disciplina> listarTodas() {
        return repository.findAll();
    }

    public Optional<Disciplina> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public List<Disciplina> listarPorCurso(Long cursoId) {
        return repository.findByCursoId(cursoId);
    }

    public Disciplina salvar(Disciplina disciplina) {
        return repository.save(disciplina);
    }

    public Disciplina atualizar(Long id, Disciplina dados) {
        Disciplina existente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Disciplina nao encontrada: " + id));
        existente.setNome(dados.getNome());
        existente.setCursoId(dados.getCursoId());
        existente.setAtivo(dados.isAtivo());
        return repository.save(existente);
    }

    /** Soft delete */
    public void desativar(Long id) {
        Disciplina existente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Disciplina nao encontrada: " + id));
        existente.setAtivo(false);
        repository.save(existente);
    }

    public void excluir(Long id) {
        repository.deleteById(id);
    }
}
