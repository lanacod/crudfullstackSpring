package com.exemplo.pessoaservice.config;

import com.exemplo.pessoaservice.model.Pessoa;
import com.exemplo.pessoaservice.repository.PessoaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PessoaDataLoader {

    @Bean
    CommandLineRunner carregarDados(PessoaRepository repository) {
        return args -> {
            repository.save(new Pessoa("Ana Silva", 22, "ana.silva@email.com", true));
            repository.save(new Pessoa("Carlos Souza", 25, "carlos.souza@email.com", true));
            repository.save(new Pessoa("Maria Lima", 20, "maria.lima@email.com", true));
            repository.save(new Pessoa("Joao Oliveira", 28, "joao.oliveira@email.com", false));
            System.out.println("✅ [pessoa-service] Dados iniciais carregados.");
        };
    }
}
