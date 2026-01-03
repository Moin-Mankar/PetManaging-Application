package com.Mankar.springProject001.service.impl;

import com.Mankar.springProject001.dto.OwnerDTO;
import com.Mankar.springProject001.exception.DuplicateOwnerIdException;
import com.Mankar.springProject001.exception.OwnerNotFoundException;
import com.Mankar.springProject001.repository.OwnerRepository;
import com.Mankar.springProject001.service.OwnerService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class OwnerServiceImpl implements OwnerService {
    private final OwnerRepository ownerRepository;
    private final String ownerAlreadyExist;
    private final String  ownerNotFound;
    public OwnerServiceImpl(OwnerRepository ownerRepository,@Value("${owner.already.exist}") String ownerAlreadyExist, @Value("${owner.not.found}") String ownerNotFound) {
        this.ownerRepository = ownerRepository;
        this.ownerAlreadyExist = ownerAlreadyExist;
        this.ownerNotFound = ownerNotFound;
    }

    @Override
    public void saveOwner(OwnerDTO ownerDTO) throws DuplicateOwnerIdException {
        if(ownerRepository.findById(ownerDTO.getId()).isPresent()){
            throw new DuplicateOwnerIdException(String.format(ownerAlreadyExist, ownerDTO.getId()));
        }else{
            ownerRepository.save(ownerDTO);
        }
    }

    @Override
    public OwnerDTO findOwner(int ownerId) throws OwnerNotFoundException {
        return ownerRepository.findById(ownerId)
                .orElseThrow(() ->
                        new OwnerNotFoundException(String.format(ownerNotFound, ownerId)));
    }

    @Override
    public void updatePetDetails(int ownerId, String petName) throws OwnerNotFoundException {
        ownerRepository.findById(ownerId)
                .orElseThrow(() ->
                        new OwnerNotFoundException(String.format(ownerNotFound, ownerId)));
        ownerRepository.updatePetDetails(ownerId, petName);
    }

    @Override
    public void deleteOwner(int ownerId) throws OwnerNotFoundException {
        ownerRepository.findById(ownerId)
                .orElseThrow(() ->
                        new OwnerNotFoundException(String.format(ownerNotFound, ownerId)));
        ownerRepository.deleteById(ownerId);
    }

    @Override
    public List<OwnerDTO> findAllOwners() {
        return ownerRepository.findAll();
    }

}
