package com.exemplo.professorservice.config;

import com.exemplo.professorservice.model.Professor;
import com.exemplo.professorservice.repository.ProfessorRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ProfessorDataLoader {

    @Bean
    CommandLineRunner carregarDados(ProfessorRepository repository) {
        return args -> {
            repository.save(new Professor("Dr. Roberto Alves", 45, "roberto@uni.com", "Engenharia de Software", true));
            repository.save(new Professor("Profa. Fernanda Costa", 38, "fernanda@uni.com", "Banco de Dados", true));
            repository.save(new Professor("Prof. Lucas Martins", 42, "lucas@uni.com", "Algoritmos", true));
            repository.save(new Professor("Dra. Patricia Nunes", 50, "patricia@uni.com", "Redes", false));
            System.out.println("✅ [professor-service] Dados iniciais carregados.");
        };
    }
}
