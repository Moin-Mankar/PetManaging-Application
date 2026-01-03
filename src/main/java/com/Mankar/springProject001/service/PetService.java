package com.Mankar.springProject001.service;

import com.Mankar.springProject001.dto.OwnerDTO;
import com.Mankar.springProject001.dto.PetDTO;
import com.Mankar.springProject001.exception.PetNotFoundException;

public interface PetService {
    PetDTO findPet(int petId) throws PetNotFoundException;
}
