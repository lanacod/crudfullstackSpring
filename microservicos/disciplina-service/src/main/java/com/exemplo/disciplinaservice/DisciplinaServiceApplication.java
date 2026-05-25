package com.exemplo.disciplinaservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Microservico: disciplina-service
 * Porta: 8084
 * Banco: H2 em memoria (disciplinadb)
 *
 * Acesso:
 *   API:        http://localhost:8084/api/disciplinas
 *   H2 Console: http://localhost:8084/h2-console
 */
@SpringBootApplication
public class DisciplinaServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(DisciplinaServiceApplication.class, args);
    }
}
