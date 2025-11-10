package com.military.assetmanagement.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String transactionType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "equipment_id", nullable = false)
    private Equipment equipment;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "source_base_id")
    private Base sourceBase;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "dest_base_id")
    private Base destBase;

    @Column(nullable = false)
    private int quantity;

    private Double unitCost;
    private Double totalCost;
    private Double movementFee;

    private String performedBy;
    private String remarks;

    private LocalDateTime createdAt = LocalDateTime.now();

    public Transaction() {}

    public Transaction(String transactionType,
                       Equipment equipment,
                       Base sourceBase,
                       Base destBase,
                       int quantity,
                       Double unitCost,
                       Double totalCost,
                       Double movementFee,
                       String performedBy,
                       String remarks) {
        this.transactionType = transactionType;
        this.equipment = equipment;
        this.sourceBase = sourceBase;
        this.destBase = destBase;
        this.quantity = quantity;
        this.unitCost = unitCost;
        this.totalCost = totalCost;
        this.movementFee = movementFee;
        this.performedBy = performedBy;
        this.remarks = remarks;
    }

    public Long getId() {
        return id;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }

    public Equipment getEquipment() {
        return equipment;
    }

    public void setEquipment(Equipment equipment) {
        this.equipment = equipment;
    }

    public Base getSourceBase() {
        return sourceBase;
    }

    public void setSourceBase(Base sourceBase) {
        this.sourceBase = sourceBase;
    }

    public Base getDestBase() {
        return destBase;
    }

    public void setDestBase(Base destBase) {
        this.destBase = destBase;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public Double getUnitCost() {
        return unitCost;
    }

    public void setUnitCost(Double unitCost) {
        this.unitCost = unitCost;
    }

    public Double getTotalCost() {
        return totalCost;
    }

    public void setTotalCost(Double totalCost) {
        this.totalCost = totalCost;
    }

    public Double getMovementFee() {
        return movementFee;
    }

    public void setMovementFee(Double movementFee) {
        this.movementFee = movementFee;
    }

    public String getPerformedBy() {
        return performedBy;
    }

    public void setPerformedBy(String performedBy) {
        this.performedBy = performedBy;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
