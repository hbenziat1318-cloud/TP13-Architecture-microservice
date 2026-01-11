package com.example.BankSoapEndpoint.repositories;

import com.example.BankSoapEndpoint.entities.Compte;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompteRepository extends JpaRepository<Compte, Long> {
}
