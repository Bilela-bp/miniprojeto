package com.example.revenda.revenda.repository;

import com.example.revenda.revenda.model.Carro;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CarroRepository extends JpaRepository <Carro,Long>{

        List<Carro> findByModeloContainingIgnoreCase(String Modelo);
}