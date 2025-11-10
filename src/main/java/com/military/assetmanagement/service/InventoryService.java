package com.military.assetmanagement.service;

import com.military.assetmanagement.entity.*;
import com.military.assetmanagement.exception.*;
import com.military.assetmanagement.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class InventoryService {

    private final InventoryRepository inventoryRepository;
    private final BaseRepository baseRepository;
    private final EquipmentRepository equipmentRepository;
    private final TransactionService transactionService;
    private final AuditService auditService;

    public InventoryService(InventoryRepository inventoryRepository,
                            BaseRepository baseRepository,
                            EquipmentRepository equipmentRepository,
                            TransactionService transactionService,
                            AuditService auditService) {
        this.inventoryRepository = inventoryRepository;
        this.baseRepository = baseRepository;
        this.equipmentRepository = equipmentRepository;
        this.transactionService = transactionService;
        this.auditService = auditService;
    }

    @Transactional
    public void purchase(Long baseId, Long equipmentId, int qty, double unitCost, String officer) {
        Base base = baseRepository.findById(baseId)
                .orElseThrow(() -> new BaseNotFoundException(baseId));
        Equipment eq = equipmentRepository.findById(equipmentId)
                .orElseThrow(() -> new EquipmentNotFoundException(equipmentId));

        Inventory inv = getOrCreateInventory(base, eq);
        inv.setPurchases(inv.getPurchases() + qty);
        inv.updateClosingBalance();
        inventoryRepository.save(inv);

        double total = qty * unitCost;
        transactionService.logTransaction("PURCHASE", eq, null, base, qty,
                unitCost, total, 0.0, officer, "Purchased by base");

        auditService.log("PURCHASE", officer,
                "Base " + base.getName() + " purchased " + qty + " units of " + eq.getName());
    }

    @Transactional
    public void transfer(Long srcBaseId, Long destBaseId, Long equipmentId, int qty, String officer) {
        if (srcBaseId.equals(destBaseId)) {
            throw new InvalidActionException("Source and destination base cannot be the same.");
        }

        Base src = baseRepository.findById(srcBaseId)
                .orElseThrow(() -> new BaseNotFoundException(srcBaseId));
        Base dest = baseRepository.findById(destBaseId)
                .orElseThrow(() -> new BaseNotFoundException(destBaseId));
        Equipment eq = equipmentRepository.findById(equipmentId)
                .orElseThrow(() -> new EquipmentNotFoundException(equipmentId));

        Inventory srcInv = getOrCreateInventory(src, eq);
        if (srcInv.getClosingBalance() < qty) {
            throw new InsufficientStockException(src.getName(), eq.getName(), qty, srcInv.getClosingBalance());
        }

        srcInv.setTransferOut(srcInv.getTransferOut() + qty);
        srcInv.updateClosingBalance();
        inventoryRepository.save(srcInv);

        Inventory destInv = getOrCreateInventory(dest, eq);
        destInv.setTransferIn(destInv.getTransferIn() + qty);
        destInv.updateClosingBalance();
        inventoryRepository.save(destInv);

        double total = qty * eq.getUnitCost();
        transactionService.logTransaction("TRANSFER", eq, src, dest, qty,
                eq.getUnitCost(), total, eq.getMovementFee(), officer, "Transfer executed between bases");

        auditService.log("TRANSFER", officer,
                "Transferred " + qty + " units of " + eq.getName() +
                        " from " + src.getName() + " to " + dest.getName());
    }

    @Transactional
    public void assign(Long baseId, Long equipmentId, int qty, String officer) {
        Base base = baseRepository.findById(baseId)
                .orElseThrow(() -> new BaseNotFoundException(baseId));
        Equipment eq = equipmentRepository.findById(equipmentId)
                .orElseThrow(() -> new EquipmentNotFoundException(equipmentId));

        Inventory inv = getOrCreateInventory(base, eq);
        if (inv.getClosingBalance() < qty) {
            throw new InsufficientStockException(base.getName(), eq.getName(), qty, inv.getClosingBalance());
        }

        inv.setAssigned(inv.getAssigned() + qty);
        inv.updateClosingBalance();
        inventoryRepository.save(inv);

        transactionService.logTransaction("ASSIGN", eq, base, null, qty,
                eq.getUnitCost(), qty * eq.getUnitCost(), 0.0, officer, "Assigned equipment to personnel");

        auditService.log("ASSIGN", officer,
                "Assigned " + qty + " units of " + eq.getName() + " at " + base.getName());
    }

    @Transactional
    public void expend(Long baseId, Long equipmentId, int qty, String officer) {
        Base base = baseRepository.findById(baseId)
                .orElseThrow(() -> new BaseNotFoundException(baseId));
        Equipment eq = equipmentRepository.findById(equipmentId)
                .orElseThrow(() -> new EquipmentNotFoundException(equipmentId));

        Inventory inv = getOrCreateInventory(base, eq);
        if (inv.getClosingBalance() < qty) {
            throw new InsufficientStockException(base.getName(), eq.getName(), qty, inv.getClosingBalance());
        }

        inv.setExpended(inv.getExpended() + qty);
        inv.updateClosingBalance();
        inventoryRepository.save(inv);

        transactionService.logTransaction("EXPEND", eq, base, null, qty,
                eq.getUnitCost(), qty * eq.getUnitCost(), 0.0, officer, "Equipment expended during mission");

        auditService.log("EXPEND", officer,
                "Expended " + qty + " units of " + eq.getName() + " at " + base.getName());
    }

    private Inventory getOrCreateInventory(Base base, Equipment eq) {
        Optional<Inventory> existing = inventoryRepository.findAll().stream()
                .filter(i -> i.getBase().getId().equals(base.getId())
                        && i.getEquipment().getId().equals(eq.getId()))
                .findFirst();

        if (existing.isPresent()) {
            return existing.get();
        }

        Inventory inv = new Inventory(base, eq, 0);
        return inventoryRepository.save(inv);
    }
}
