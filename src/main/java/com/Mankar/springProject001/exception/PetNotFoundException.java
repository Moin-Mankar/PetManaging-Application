package com.Mankar.springProject001.exception;

public class PetNotFoundException extends Exception{

    public PetNotFoundException(String petNotFound) {
        super(petNotFound);
    }
}
