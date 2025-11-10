package com.military.assetmanagement.service;

import com.military.assetmanagement.entity.Inventory;
import com.military.assetmanagement.repository.InventoryRepository;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class DashboardService {

    private final InventoryRepository inventoryRepository;

    public DashboardService(InventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
    }

    public List<Map<String, Object>> getBaseSummary() {
        List<Inventory> allInventories = inventoryRepository.findAll();

        return allInventories.stream()
                .collect(Collectors.groupingBy(
                        inv -> inv.getBase().getName(),
                        Collectors.summingInt(Inventory::getClosingBalance)
                ))
                .entrySet()
                .stream()
                .map(entry -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("base", entry.getKey());
                    map.put("totalAssets", entry.getValue());
                    return map;
                })
                .collect(Collectors.toList());
    }

    public List<Map<String, Object>> getEquipmentSummary() {
        List<Inventory> allInventories = inventoryRepository.findAll();

        return allInventories.stream()
                .collect(Collectors.groupingBy(
                        inv -> inv.getEquipment().getName(),
                        Collectors.summingInt(Inventory::getClosingBalance)
                ))
                .entrySet()
                .stream()
                .map(entry -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("equipment", entry.getKey());
                    map.put("totalAcrossBases", entry.getValue());
                    return map;
                })
                .collect(Collectors.toList());
    }

    public Map<String, Object> getBaseSummaryByBaseId(Long baseId) {
        List<Inventory> baseInventory = inventoryRepository.findByBaseId(baseId);

        int opening = baseInventory.stream().mapToInt(Inventory::getOpeningBalance).sum();
        int closing = baseInventory.stream().mapToInt(Inventory::getClosingBalance).sum();
        int assigned = baseInventory.stream().mapToInt(Inventory::getAssigned).sum();
        int expended = baseInventory.stream().mapToInt(Inventory::getExpended).sum();

        Map<String, Object> result = new HashMap<>();
        result.put("baseId", baseId);
        result.put("opening", opening);
        result.put("closing", closing);
        result.put("assigned", assigned);
        result.put("expended", expended);
        result.put("netMovement", closing - opening);
        return result;
    }

    public List<Map<String, Object>> getEquipmentSummaryByBase(Long baseId) {
        List<Inventory> baseInventory = inventoryRepository.findByBaseId(baseId);

        return baseInventory.stream()
                .map(inv -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("equipment", inv.getEquipment().getName());
                    map.put("type", inv.getEquipment().getEquipmentType().getName());
                    map.put("quantity", inv.getClosingBalance());
                    map.put("status", inv.getEquipment().getStatus());
                    return map;
                })
                .collect(Collectors.toList());
    }
}
