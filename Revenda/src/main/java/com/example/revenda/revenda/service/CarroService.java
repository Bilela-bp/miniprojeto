package com.example.revenda.revenda.service;


import com.example.revenda.revenda.model.Carro;
import com.example.revenda.revenda.repository.CarroRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarroService {
    private final CarroRepository repository;

    public CarroService (CarroRepository repository) {this.repository = repository;}

    public List<Carro> listar(){ return repository.findAll();}

    public Carro Salvar( Carro carro){ return repository.save(carro);}

    public void Deletar (Long Modelo){ repository.deleteById(Modelo); }

    public Carro buscarPorModelo (String Modelo){ return repository.findByModeloContainingIgnoreCase (Modelo);}

}
