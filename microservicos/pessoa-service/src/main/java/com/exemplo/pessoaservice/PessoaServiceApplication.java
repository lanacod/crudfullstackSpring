package com.exemplo.pessoaservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Microservico: pessoa-service
 * Porta: 8082
 * Banco: H2 em memoria (pessoadb)
 *
 * Acesso:
 *   API:        http://localhost:8082/api/pessoas
 *   H2 Console: http://localhost:8082/h2-console
 */
@SpringBootApplication
public class PessoaServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(PessoaServiceApplication.class, args);
    }
}
