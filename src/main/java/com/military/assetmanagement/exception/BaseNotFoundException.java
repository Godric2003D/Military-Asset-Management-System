package com.military.assetmanagement.exception;

public class BaseNotFoundException extends RuntimeException {
    public BaseNotFoundException(Long baseId) {
        super("Base with ID " + baseId + " not found in the database.");
    }
}
