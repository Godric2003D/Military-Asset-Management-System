package com.military.assetmanagement.util;

import com.military.assetmanagement.dto.RequestDTO;
import com.military.assetmanagement.entity.Request;

public class RequestMapper {

    public static RequestDTO toDTO(Request r) {
        return new RequestDTO(
                r.getId(),
                r.getRequestType(),
                r.getSourceBase() != null ? r.getSourceBase().getName() : null,
                r.getDestBase() != null ? r.getDestBase().getName() : null,
                r.getEquipment() != null ? r.getEquipment().getName() : null,
                r.getQuantity(),
                r.getEstimatedCost(),
                r.getStatus(),
                r.getRequestedBy(),
                r.getApprovedBy(),
                r.getRemarks(),
                r.getCreatedAt()
        );
    }
}
