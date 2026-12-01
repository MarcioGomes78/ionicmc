package com.marcio.ionicmc.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.marcio.ionicmc.domain.Cidade;
import com.marcio.ionicmc.repositories.CidadeRepository;

@Service 
public class CidadeService {

    @Autowired 
    private CidadeRepository repo;

    public List<Cidade> findByEstado(Integer estadoId) {
        return  repo.findCidades(estadoId);
    }
}
