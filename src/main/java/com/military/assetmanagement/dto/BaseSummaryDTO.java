package com.military.assetmanagement.dto;

public record BaseSummaryDTO(Long baseId, String baseName, int totalAssets, int opening, int closing, int assigned, int expended, int netMovement) {}
