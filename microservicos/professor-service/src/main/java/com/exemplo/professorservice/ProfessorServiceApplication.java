package com.exemplo.professorservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Microservico: professor-service
 * Porta: 8085
 * Banco: H2 em memoria (professordb)
 *
 * Acesso:
 *   API:        http://localhost:8085/api/professores
 *   H2 Console: http://localhost:8085/h2-console
 */
@SpringBootApplication
public class ProfessorServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(ProfessorServiceApplication.class, args);
    }
}
