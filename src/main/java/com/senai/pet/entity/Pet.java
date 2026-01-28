package com.senai.pet.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.aot.generate.GeneratedTypeReference;

@Entity
@Table(name= "tb_pet")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Pet {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private long id;


    private String nome;
    private int idade;
    private Porte porte;
    private Tipo tipo;
    private String raca;

    public Pet(String nome, int idade,
               Porte porte, String raca, Tipo tipo) {
        this.nome = nome;
        this.idade = idade;
        this.porte = porte;
        this.raca = raca;
        this.tipo = tipo;
    }

    }
