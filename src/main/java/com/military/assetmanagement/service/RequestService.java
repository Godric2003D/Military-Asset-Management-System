package com.military.assetmanagement.service;

import com.military.assetmanagement.entity.*;
import com.military.assetmanagement.exception.*;
import com.military.assetmanagement.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class RequestService {

    private final RequestRepository requestRepository;
    private final BaseRepository baseRepository;
    private final EquipmentRepository equipmentRepository;
    private final InventoryService inventoryService;
    private final AuditService auditService;

    public RequestService(RequestRepository requestRepository,
                          BaseRepository baseRepository,
                          EquipmentRepository equipmentRepository,
                          InventoryService inventoryService,
                          AuditService auditService) {
        this.requestRepository = requestRepository;
        this.baseRepository = baseRepository;
        this.equipmentRepository = equipmentRepository;
        this.inventoryService = inventoryService;
        this.auditService = auditService;
    }

    @Transactional
    public Request createRequest(String requestType, Long sourceBaseId, Long destBaseId,
                                 Long equipmentId, int qty, String requestedBy, String remarks) {
        Base source = baseRepository.findById(sourceBaseId)
                .orElseThrow(() -> new BaseNotFoundException(sourceBaseId));

        Base dest = destBaseId != null
                ? baseRepository.findById(destBaseId)
                .orElseThrow(() -> new BaseNotFoundException(destBaseId))
                : null;

        Equipment equipment = equipmentId != null
                ? equipmentRepository.findById(equipmentId)
                .orElseThrow(() -> new EquipmentNotFoundException(equipmentId))
                : null;

        List<String> validTypes = List.of("EQUIPMENT", "TROOP", "LOGISTICS_PETITION", "INTERBASE_REQUEST");
        if (!validTypes.contains(requestType.toUpperCase())) {
            throw new InvalidRequestTypeException(requestType);
        }

        Request req = new Request(
                requestType.toUpperCase(),
                source,
                dest,
                equipment,
                qty,
                equipment != null ? equipment.getUnitCost() * qty : null,
                requestedBy,
                remarks
        );

        requestRepository.save(req);
        auditService.log("CREATE_REQUEST", requestedBy,
                "Created " + requestType + " request from " + source.getName() +
                        (dest != null ? " to " + dest.getName() : "") + ".");
        return req;
    }

    @Transactional
    public Request approveByCommander(Long requestId, String commanderName) {
        Request req = requestRepository.findById(requestId)
                .orElseThrow(() -> new RequestNotFoundException(requestId));

        if (req.getStatus() != RequestStatus.PENDING) {
            throw new InvalidActionException("Only PENDING requests can be approved by Commander.");
        }

        req.setApprovedBy(commanderName);
        req.setStatus(RequestStatus.FORWARDED_TO_ADMIN);
        req.setRemarks("Approved by Base Commander and forwarded to Admin.");
        req.setUpdatedAt(java.time.LocalDateTime.now());
        requestRepository.save(req);

        auditService.log("COMMANDER_APPROVAL", commanderName,
                "Approved and forwarded request ID " + req.getId() + " (" + req.getRequestType() + ").");
        return req;
    }

    @Transactional
    public Request rejectByCommander(Long requestId, String commanderName, String reason) {
        Request req = requestRepository.findById(requestId)
                .orElseThrow(() -> new RequestNotFoundException(requestId));

        if (req.getStatus() != RequestStatus.PENDING) {
            throw new InvalidActionException("Only PENDING requests can be rejected by Commander.");
        }

        req.setStatus(RequestStatus.REJECTED);
        req.setApprovedBy(commanderName);
        req.setRemarks("Rejected by Commander: " + reason);
        req.setUpdatedAt(java.time.LocalDateTime.now());
        requestRepository.save(req);

        auditService.log("COMMANDER_REJECTION", commanderName,
                "Rejected request ID " + req.getId() + " (" + req.getRequestType() + "). Reason: " + reason);
        return req;
    }

    @Transactional
    public Request approveByAdmin(Long requestId, String adminName) {
        Request req = requestRepository.findById(requestId)
                .orElseThrow(() -> new RequestNotFoundException(requestId));

        if (req.getStatus() != RequestStatus.FORWARDED_TO_ADMIN) {
            throw new InvalidActionException("Only requests forwarded to Admin can be approved.");
        }

        req.setStatus(RequestStatus.APPROVED_BY_ADMIN);
        req.setApprovedBy(adminName);
        req.setRemarks("Approved by Central Command. Transfer initiated.");
        req.setUpdatedAt(java.time.LocalDateTime.now());
        requestRepository.save(req);

        if (req.getEquipment() != null && req.getDestBase() != null) {
            inventoryService.transfer(
                    req.getSourceBase().getId(),
                    req.getDestBase().getId(),
                    req.getEquipment().getId(),
                    req.getQuantity(),
                    adminName
            );
        }

        req.setStatus(RequestStatus.COMPLETED);
        req.setRemarks("Transfer successfully completed.");
        requestRepository.save(req);

        auditService.log("ADMIN_APPROVAL", adminName,
                "Approved and completed request ID " + req.getId() + " (" + req.getRequestType() + ").");
        return req;
    }

    @Transactional
    public Request rejectByAdmin(Long requestId, String adminName, String reason) {
        Request req = requestRepository.findById(requestId)
                .orElseThrow(() -> new RequestNotFoundException(requestId));

        if (req.getStatus() != RequestStatus.FORWARDED_TO_ADMIN) {
            throw new InvalidActionException("Only requests forwarded to Admin can be rejected.");
        }

        req.setStatus(RequestStatus.REJECTED_BY_ADMIN);
        req.setApprovedBy(adminName);
        req.setRemarks("Rejected by Admin: " + reason);
        req.setUpdatedAt(java.time.LocalDateTime.now());
        requestRepository.save(req);

        auditService.log("ADMIN_REJECTION", adminName,
                "Rejected request ID " + req.getId() + " (" + req.getRequestType() + "). Reason: " + reason);
        return req;
    }

    public List<Request> getRequestsByBase(Long baseId) {
        baseRepository.findById(baseId)
                .orElseThrow(() -> new BaseNotFoundException(baseId));
        return requestRepository.findBySourceBaseId(baseId);
    }

    public List<Request> getPendingRequests() {
        return requestRepository.findByStatus(RequestStatus.PENDING);
    }

    public List<Request> getAllRequests() {
        return requestRepository.findAll();
    }
}
