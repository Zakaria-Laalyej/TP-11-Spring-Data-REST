package com.example;

import com.example.entity.Compte;
import com.example.entity.Client;
import com.example.entity.TypeCompte;
import com.example.repository.CompteRepository;
import com.example.repository.ClientRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;

import java.util.Date;
import java.util.ArrayList;

@SpringBootApplication
public class MsBanqueApplication {

    public static void main(String[] args) {
        SpringApplication.run(MsBanqueApplication.class, args);
    }

    @Bean
    CommandLineRunner start(
            CompteRepository compteRepository,
            ClientRepository clientRepository,
            RepositoryRestConfiguration restConfiguration) {

        return args -> {

            restConfiguration.exposeIdsFor(Compte.class, Client.class);

            Client c1 = clientRepository.save(
                    new Client(null, "Amal", "amal@gmail.com", new ArrayList<>()));

            Client c2 = clientRepository.save(
                    new Client(null, "Zakaria", "zakaria@gmail.com", new ArrayList<>()));

            compteRepository.save(new Compte(null, Math.random() * 9000,
                    new Date(), TypeCompte.EPARGNE, c1));

            compteRepository.save(new Compte(null, Math.random() * 9000,
                    new Date(), TypeCompte.COURANT, c1));

            compteRepository.save(new Compte(null, Math.random() * 9000,
                    new Date(), TypeCompte.EPARGNE, c2));

            compteRepository.findAll().forEach(c -> {
                System.out.println(c.toString());
            });
        };
    }
}
