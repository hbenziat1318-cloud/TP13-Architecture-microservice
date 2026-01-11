package com.example.BankSoapEndpoint.ws;

import com.example.BankSoapEndpoint.entities.Compte;
import com.example.BankSoapEndpoint.entities.TypeCompte;
import com.example.BankSoapEndpoint.repositories.CompteRepository;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.List;

@Component
@WebService(serviceName = "BanqueWS")
@RequiredArgsConstructor
public class BanqueSoapService {

    private final CompteRepository repo;

    @WebMethod
    public List<Compte> getComptes() {
        return repo.findAll();
    }

    @WebMethod
    public Compte getCompteById(@WebParam(name = "id") Long id) {
        return repo.findById(id).orElse(null);
    }

    @WebMethod
    public Compte createCompte(
            @WebParam(name = "solde") double solde,
            @WebParam(name = "type") TypeCompte type
    ) {
        Compte c = new Compte(null, solde, new Date(), type);
        return repo.save(c);
    }

    @WebMethod
    public boolean deleteCompte(@WebParam(name = "id") Long id) {
        if (!repo.existsById(id)) return false;
        repo.deleteById(id);
        return true;
    }
}
