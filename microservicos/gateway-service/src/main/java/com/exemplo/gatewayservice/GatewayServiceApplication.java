package com.exemplo.gatewayservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Nivel 5 — API Gateway (Opcao B: gateway manual com RestTemplate)
 *
 * Porta: 8080 (portaria unica do bairro de microservicos)
 *
 * Todas as requisicoes entram aqui e sao roteadas para o servico correto:
 *   /gateway/matriculas  -> matricula-service :8081
 *   /gateway/pessoas     -> pessoa-service    :8082
 *   /gateway/cursos      -> curso-service     :8083
 *   /gateway/disciplinas -> disciplina-service:8084
 *   /gateway/professores -> professor-service :8085
 *   /gateway/turmas      -> turma-service     :8086
 *
 * Nao usa JPA, nao usa banco de dados — apenas repassa requisicoes HTTP.
 */
@SpringBootApplication
public class GatewayServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(GatewayServiceApplication.class, args);
    }
}
