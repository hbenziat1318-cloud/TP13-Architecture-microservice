package com.example.BankSoapEndpoint;

import com.example.BankSoapEndpoint.entities.Compte;
import com.example.BankSoapEndpoint.entities.TypeCompte;
import com.example.BankSoapEndpoint.repositories.CompteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;

@SpringBootApplication
public class BankSoapEndpointApplication {

    public static void main(String[] args) {
        SpringApplication.run(BankSoapEndpointApplication.class, args);
    }

    // Données initiales (pratique pour tester SoapUI directement)
    @Bean
    CommandLineRunner initData(CompteRepository repo) {
        return args -> {
            repo.save(new Compte(null, 1500.0, new Date(), TypeCompte.COURANT));
            repo.save(new Compte(null, 8200.0, new Date(), TypeCompte.EPARGNE));
        };
    }
}
