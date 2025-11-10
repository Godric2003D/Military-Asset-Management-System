package com.military.assetmanagement.dto;

public record InventoryDTO(Long id, String baseName, String equipmentName, int openingBalance, int closingBalance, int assigned, int expended) {}
