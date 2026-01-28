package com.senai.pet.DTO.PetDTO;

import com.senai.pet.entity.Pet;
import com.senai.pet.entity.Porte;
import com.senai.pet.entity.Tipo;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PetDTO {


    @NotBlank
    private String nome;
    private int idade;
    @NotNull
    private Porte porte;
    @NotBlank
    private String raca;
    @NotNull
    private Tipo tipo;

public PetDTO(Pet pet) {
        this.nome = pet.getNome();
        this.tipo = pet.getTipo();
        this.idade = pet.getIdade();
        this.porte = pet.getPorte();
        this.raca = pet.getRaca();
    }
}


