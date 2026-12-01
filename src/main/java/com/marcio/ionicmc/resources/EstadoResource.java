package com.marcio.ionicmc.resources;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.marcio.ionicmc.domain.Cidade;
import com.marcio.ionicmc.domain.Estado;
import com.marcio.ionicmc.dto.CidadeDTO;
import com.marcio.ionicmc.dto.EstadoDTO;
import com.marcio.ionicmc.services.CidadeService;
import com.marcio.ionicmc.services.EstadoService;

// Controlador REST responsável pelos endpoints de estados
@RestController 
@RequestMapping(value="/estados")
public class EstadoResource {

    // Injeta o serviço de estados
    @Autowired 
    private EstadoService service;

    // Injeta o serviço de cidades
    @Autowired 
    private CidadeService cidadeService;

    // Endpoint GET /estados para listar todos os estados
    @RequestMapping(method=RequestMethod.GET)
    public ResponseEntity<List<EstadoDTO>> findAll() {
        // Busca todos os estados ordenados por nome no serviço
        List<Estado> list = service.findAll();
        // Converte a lista de entidades Estado para uma lista de EstadoDTO
        List<EstadoDTO> listDto = list.stream().map(obj -> new EstadoDTO(obj)).collect(Collectors.toList());
        // Retorna a lista de DTOs com o código HTTP 200 (OK)
        return ResponseEntity.ok().body(listDto);
    }

    // Endpoint GET /estados/{estadoId}/cidades para listar as cidades de um estado específico
    @RequestMapping(value = "/{estadoId}/cidades", method=RequestMethod.GET)
    public ResponseEntity<List<CidadeDTO>> findCidades(@PathVariable Integer estadoId) {
        // Busca as cidades pertencentes ao estado informado pelo estadoId
        List<Cidade> list = cidadeService.findByEstado(estadoId);
        // Converte a lista de entidades Cidade para uma lista de CidadeDTO
        List<CidadeDTO> listDto = list.stream().map(obj -> new CidadeDTO(obj)).collect(Collectors.toList());
        // Retorna a lista de DTOs com o código HTTP 200 (OK)
        return ResponseEntity.ok().body(listDto);
    }
}