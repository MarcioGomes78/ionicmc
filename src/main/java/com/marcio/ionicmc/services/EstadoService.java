package com.marcio.ionicmc.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.marcio.ionicmc.domain.Estado;
import com.marcio.ionicmc.repositories.EstadoRepository;

@Service // transforma a classe em um componente do Spring
public class EstadoService {

    private final EstadoRepository repo; // injeção de dependência

    // Construtor para injeção de dependência
    public EstadoService(EstadoRepository repo) {
        this.repo = repo;
    }

    public List<Estado> findAll() {
        return repo.findAllByOrderByName();
    }
}
