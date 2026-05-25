package com.exemplo.disciplinaservice.config;

import com.exemplo.disciplinaservice.model.Disciplina;
import com.exemplo.disciplinaservice.repository.DisciplinaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DisciplinaDataLoader {

    @Bean
    CommandLineRunner carregarDados(DisciplinaRepository repository) {
        return args -> {
            repository.save(new Disciplina("Algoritmos e Logica", 1L, true));
            repository.save(new Disciplina("Programacao Orientada a Objetos", 1L, true));
            repository.save(new Disciplina("Estruturas de Dados", 2L, true));
            repository.save(new Disciplina("Banco de Dados Relacional", 2L, true));
            repository.save(new Disciplina("Redes de Computadores", 3L, false));
            System.out.println("✅ [disciplina-service] Dados iniciais carregados.");
        };
    }
}
