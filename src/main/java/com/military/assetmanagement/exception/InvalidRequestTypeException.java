package com.military.assetmanagement.exception;

public class InvalidRequestTypeException extends RuntimeException {

    public InvalidRequestTypeException(String type) {
        super("Invalid request type: '" + type +
                "'. Allowed types are: EQUIPMENT, TROOP, LOGISTICS_PETITION, and INTERBASE_REQUEST.");
    }
}
