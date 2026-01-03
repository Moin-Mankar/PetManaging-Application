package com.Mankar.springProject001.service.impl;

import com.Mankar.springProject001.dto.PetDTO;
import com.Mankar.springProject001.exception.PetNotFoundException;
import com.Mankar.springProject001.repository.PetRepository;
import com.Mankar.springProject001.service.PetService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class PetServiceImpl implements PetService {
    private final PetRepository petRepository;
    private final String  petNotFound;

    public PetServiceImpl(PetRepository petRepository, @Value("${pet.not.found}") String petNotFound) {
        this.petRepository = petRepository;
        this.petNotFound = petNotFound;
    }

    @Override
    public PetDTO findPet(int petId) throws PetNotFoundException {
        return petRepository.findById(petId).orElseThrow(() -> new PetNotFoundException(String.format(petNotFound, petId)));
    }
}
