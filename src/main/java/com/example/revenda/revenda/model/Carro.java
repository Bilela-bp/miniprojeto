package com.example.revenda.revenda.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@Entity
public class Carro {


    @NotBlank (message = "Marca do carro não pode ser nula.")
    private String marca;

    @NotBlank (message = "O modelo do carro é obrigatório!")
    private String modelo;

    @NotBlank ( message = "O ano do carro é obrigatório!")
    @Min( value = 1886, message = "O ano do carro não pode ser inferior a 1886!")
    @Max(value = 2026, message = " O ano do carro não pode ser superior a 2026!")
    private Date ano;

    @NotBlank (message = "O valor do carro não pode ser inferior a R$15.000,00")
    @Min(value = 15000)
    private Double valor;

    public Carro (){}
}
