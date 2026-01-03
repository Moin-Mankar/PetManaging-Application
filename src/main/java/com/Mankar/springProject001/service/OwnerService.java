package com.Mankar.springProject001.service;

import com.Mankar.springProject001.dto.OwnerDTO;
import com.Mankar.springProject001.exception.DuplicateOwnerIdException;
import com.Mankar.springProject001.exception.OwnerNotFoundException;

import java.util.List;

public interface OwnerService {
    void saveOwner(OwnerDTO ownerDTO) throws DuplicateOwnerIdException;

    OwnerDTO findOwner(int ownerId) throws OwnerNotFoundException;

    void updatePetDetails(int ownerId, String  petName) throws OwnerNotFoundException;

    void deleteOwner(int ownerId) throws OwnerNotFoundException;

    List<OwnerDTO> findAllOwners();
}
