package com.senai.pet.PetDTO;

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
    @NotBlank
    private Porte porte;
    @NotBlank
    private Tipo tipo;
    private String raca;

public PetDTO(Pet pet) {
        this.nome = pet.getNome();
        this.tipo = pet.getTipo();
        this.idade = pet.getIdade();
        this.porte = pet.getPorte();
        this.raca = pet.getRaca();
    }
}


