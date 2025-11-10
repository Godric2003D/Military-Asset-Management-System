package com.military.assetmanagement.dto;

import com.military.assetmanagement.entity.RequestStatus;
import java.time.LocalDateTime;

public record RequestDTO(
        Long id,
        String requestType,
        String sourceBase,
        String destBase,
        String equipment,
        int quantity,
        Double estimatedCost,
        RequestStatus status,
        String requestedBy,
        String approvedBy,
        String remarks,
        LocalDateTime createdAt
) {}
