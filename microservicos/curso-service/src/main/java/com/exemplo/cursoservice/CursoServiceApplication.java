package com.exemplo.cursoservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Microservico: curso-service
 * Porta: 8083
 * Banco: H2 em memoria (cursodb)
 *
 * Acesso:
 *   API:        http://localhost:8083/api/cursos
 *   H2 Console: http://localhost:8083/h2-console
 */
@SpringBootApplication
public class CursoServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(CursoServiceApplication.class, args);
    }
}
