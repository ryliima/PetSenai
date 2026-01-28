package com.senai.pet.controller;

import com.senai.pet.DTO.PetDTO.PetDTO;
import com.senai.pet.service.PetService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("pet")
public class PetController {

    private PetService petService;

    public PetController (PetService petService) {
        this.petService = petService;
    }

    @PostMapping
    public ResponseEntity<?> savePet(@Valid @RequestBody PetDTO dto) {
        petService.salvarPet(dto);
        return ResponseEntity.ok("Salvo meu amigo(a)");

    }

}
