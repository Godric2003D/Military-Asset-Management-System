package com.military.assetmanagement.exception;

public class RequestNotFoundException extends RuntimeException {

    public RequestNotFoundException(Long requestId) {
        super("Request with ID " + requestId + " does not exist in the system.");
    }
}
