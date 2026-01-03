package com.Mankar.springProject001.exception;

public class DuplicateOwnerIdException extends Exception {

    public DuplicateOwnerIdException(String message){
        super(message);
    }
}
