package com.military.assetmanagement.controller;

import com.military.assetmanagement.service.DashboardService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.*;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "*") // allows frontend (React) access later
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/base-summary")
    public ResponseEntity<List<Map<String, Object>>> getBaseSummary() {
        List<Map<String, Object>> summary = dashboardService.getBaseSummary();
        return ResponseEntity.ok(summary);
    }

    @GetMapping("/equipment-summary")
    public ResponseEntity<List<Map<String, Object>>> getEquipmentSummary() {
        List<Map<String, Object>> summary = dashboardService.getEquipmentSummary();
        return ResponseEntity.ok(summary);
    }
    @GetMapping("/base/{baseId}")
    public ResponseEntity<Map<String, Object>> getBaseSummaryById(@PathVariable Long baseId) {
        Map<String, Object> summary = dashboardService.getBaseSummaryByBaseId(baseId);
        return ResponseEntity.ok(summary);
    }

    @GetMapping("/equipment/{baseId}")
    public ResponseEntity<List<Map<String, Object>>> getEquipmentSummaryByBase(@PathVariable Long baseId) {
        List<Map<String, Object>> summary = dashboardService.getEquipmentSummaryByBase(baseId);
        return ResponseEntity.ok(summary);
    }

}
