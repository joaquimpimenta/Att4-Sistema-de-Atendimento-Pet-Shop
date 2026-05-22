package org.example.repository;

import org.example.model.Pet;

import java.util.HashMap;

public class PetRepository {

    private HashMap<Integer, Pet> petRepository = new HashMap<>();

    public Pet criarPet(Pet pet){
        return petRepository.put(pet.getId(), pet);
    }

}
