package com.exemplo.crudmongo.config;

import com.exemplo.crudmongo.Model.Avaliacao;
import com.exemplo.crudmongo.repository.AvaliacaoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.github.javafaker.Faker;

import java.util.Locale;
import java.util.concurrent.TimeUnit;

@Configuration
public class AvaliacaoDataLoader {

    @Bean
    CommandLineRunner loadAvaliacaoDatabase(AvaliacaoRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                Faker faker = new Faker(new Locale("pt-BR"));

                for (int i = 0; i < 200; i++) {
                    Avaliacao avaliacao = new Avaliacao();
                    avaliacao.setPessoaId(faker.number().numberBetween(1L, 201L));
                    avaliacao.setDisciplinaId(faker.number().numberBetween(1L, 201L));
                    avaliacao.setNota(faker.number().randomDouble(1, 0, 10));
                    avaliacao.setData(faker.date().past(365, TimeUnit.DAYS).toString());
                    avaliacao.setAtivo(faker.bool().bool());
                    repository.save(avaliacao);
                }

                System.out.println("✅ Banco de avaliacoes populado com 200 registros!");
            } else {
                System.out.println("ℹ️ Banco de avaliacoes já contém dados, não foi necessário repopular.");
            }
        };
    }
}
