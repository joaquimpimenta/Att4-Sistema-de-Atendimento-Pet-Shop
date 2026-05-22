package org.example.service;

import org.example.repository.*;
import org.example.model.Pet;

public class PetService
{
    PetRepository petR;

    public PetService(PetRepository petR)
    {
        this.petR = petR;
    }

    public Pet cadastrarPet(Pet pet)
    {
        if(pet.getCliente().equals(null))
        {
            throw new IllegalArgumentException("O pet deve ter um cliente.");
        }

        return petR.criarPet(pet);
    }

}
