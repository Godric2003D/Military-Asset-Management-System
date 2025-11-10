package com.military.assetmanagement.exception;

public class EquipmentNotFoundException extends RuntimeException {
    public EquipmentNotFoundException(Long equipmentId) {
        super("Equipment with ID " + equipmentId + " not found in the inventory.");
    }
}
