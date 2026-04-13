package com.example.revenda.revenda.controller;

import com.example.revenda.revenda.model.Carro;
import com.example.revenda.revenda.service.CarroService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/Carro")
public class CarroController {

    private final CarroService service;

    public CarroController(CarroService service){ this.service = service;}

    @GetMapping
    public List<Carro> listar(){return service.listar();
    }

    @PostMapping
    public Carro criar(@RequestBody @Valid Carro carro){
        return service.inserir(carro);
    }
}
