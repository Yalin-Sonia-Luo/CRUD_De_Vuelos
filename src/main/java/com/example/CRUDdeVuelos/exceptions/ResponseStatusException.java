package com.example.CRUDdeVuelos.exceptions;

public class ResponseStatusException extends RuntimeException {
    public ResponseStatusException(String message) {
        super(message);
    }
}
