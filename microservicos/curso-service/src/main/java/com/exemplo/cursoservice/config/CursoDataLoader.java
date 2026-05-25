package com.exemplo.cursoservice.config;

import com.exemplo.cursoservice.model.Curso;
import com.exemplo.cursoservice.repository.CursoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CursoDataLoader {

    @Bean
    CommandLineRunner carregarDados(CursoRepository repository) {
        return args -> {
            repository.save(new Curso("Engenharia de Software", 3200, true));
            repository.save(new Curso("Ciencia da Computacao", 3000, true));
            repository.save(new Curso("Sistemas de Informacao", 2800, true));
            repository.save(new Curso("Analise e Desenvolvimento", 1600, false));
            System.out.println("✅ [curso-service] Dados iniciais carregados.");
        };
    }
}
