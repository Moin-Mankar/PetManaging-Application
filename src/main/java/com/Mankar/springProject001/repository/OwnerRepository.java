package com.Mankar.springProject001.repository;

import com.Mankar.springProject001.dto.OwnerDTO;
import com.Mankar.springProject001.exception.DuplicateOwnerIdException;

import java.util.List;
import java.util.Optional;

public interface OwnerRepository {
    void save(OwnerDTO ownerDTO) throws DuplicateOwnerIdException;

    Optional<OwnerDTO> findById(int ownerId);

    void updatePetDetails(int ownerId, String  petName) ;

    void deleteById(int ownerId);

    List<OwnerDTO> findAll();
}
