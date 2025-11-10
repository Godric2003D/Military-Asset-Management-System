package com.military.assetmanagement.controller;

import com.military.assetmanagement.dto.RequestDTO;
import com.military.assetmanagement.entity.Request;
import com.military.assetmanagement.service.RequestService;
import com.military.assetmanagement.util.RequestMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/requests")
@CrossOrigin(origins = "*")
public class RequestController {

    private final RequestService requestService;

    public RequestController(RequestService requestService) {
        this.requestService = requestService;
    }

    @PostMapping
    public ResponseEntity<RequestDTO> createRequest(
            @RequestParam String requestType,
            @RequestParam Long sourceBaseId,
            @RequestParam(required = false) Long destBaseId,
            @RequestParam(required = false) Long equipmentId,
            @RequestParam int quantity,
            @RequestParam String requestedBy,
            @RequestParam(required = false) String remarks
    ) {
        Request req = requestService.createRequest(requestType, sourceBaseId, destBaseId, equipmentId, quantity, requestedBy, remarks);
        return ResponseEntity.ok(RequestMapper.toDTO(req));
    }

    @PutMapping("/{id}/commander-approve")
    public ResponseEntity<RequestDTO> approveByCommander(
            @PathVariable Long id,
            @RequestParam String commanderName
    ) {
        Request req = requestService.approveByCommander(id, commanderName);
        return ResponseEntity.ok(RequestMapper.toDTO(req));
    }

    @PutMapping("/{id}/commander-reject")
    public ResponseEntity<RequestDTO> rejectByCommander(
            @PathVariable Long id,
            @RequestParam String commanderName,
            @RequestParam String reason
    ) {
        Request req = requestService.rejectByCommander(id, commanderName, reason);
        return ResponseEntity.ok(RequestMapper.toDTO(req));
    }

    @PutMapping("/{id}/admin-approve")
    public ResponseEntity<RequestDTO> approveByAdmin(
            @PathVariable Long id,
            @RequestParam String adminName
    ) {
        Request req = requestService.approveByAdmin(id, adminName);
        return ResponseEntity.ok(RequestMapper.toDTO(req));
    }

    @PutMapping("/{id}/admin-reject")
    public ResponseEntity<RequestDTO> rejectByAdmin(
            @PathVariable Long id,
            @RequestParam String adminName,
            @RequestParam String reason
    ) {
        Request req = requestService.rejectByAdmin(id, adminName, reason);
        return ResponseEntity.ok(RequestMapper.toDTO(req));
    }

    @GetMapping("/base/{baseId}")
    public ResponseEntity<List<RequestDTO>> getRequestsByBase(@PathVariable Long baseId) {
        List<RequestDTO> list = requestService.getRequestsByBase(baseId)
                .stream().map(RequestMapper::toDTO).toList();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/pending")
    public ResponseEntity<List<RequestDTO>> getPendingRequests() {
        List<RequestDTO> list = requestService.getPendingRequests()
                .stream().map(RequestMapper::toDTO).collect(java.util.stream.Collectors.toList());

        return ResponseEntity.ok(list);
    }

    @GetMapping("/all")
    public ResponseEntity<List<RequestDTO>> getAllRequests() {
        List<RequestDTO> list = requestService.getAllRequests()
                .stream().map(RequestMapper::toDTO).collect(java.util.stream.Collectors.toList());

        return ResponseEntity.ok(list);
    }
}
