package com.military.assetmanagement.exception;

public class InsufficientStockException extends RuntimeException {
    public InsufficientStockException(String baseName, String equipmentName, int requested, int available) {
        super("Not enough stock at " + baseName + " for " + equipmentName +
                ". Requested: " + requested + ", Available: " + available + ".");
    }
}
