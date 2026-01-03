package com.Mankar.springProject001.repository;

import com.Mankar.springProject001.dto.OwnerDTO;
import com.Mankar.springProject001.dto.PetDTO;

import java.util.Optional;

public interface PetRepository {
    Optional<PetDTO> findById(int petId);
}
