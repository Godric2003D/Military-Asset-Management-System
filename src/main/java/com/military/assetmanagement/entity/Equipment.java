package com.military.assetmanagement.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "equipment")
public class Equipment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    private Double unitCost;
    private Double movementFee;
    private String status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "equipment_type_id")
    private EquipmentType equipmentType;

    public Equipment() {}

    public Equipment(String name, Double unitCost, Double movementFee, String status, EquipmentType equipmentType) {
        this.name = name;
        this.unitCost = unitCost;
        this.movementFee = movementFee;
        this.status = status;
        this.equipmentType = equipmentType;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getUnitCost() {
        return unitCost;
    }

    public void setUnitCost(Double unitCost) {
        this.unitCost = unitCost;
    }

    public Double getMovementFee() {
        return movementFee;
    }

    public void setMovementFee(Double movementFee) {
        this.movementFee = movementFee;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public EquipmentType getEquipmentType() {
        return equipmentType;
    }

    public void setEquipmentType(EquipmentType equipmentType) {
        this.equipmentType = equipmentType;
    }

    @Override
    public String toString() {
        return "Equipment{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", unitCost=" + unitCost +
                ", movementFee=" + movementFee +
                ", status='" + status + '\'' +
                '}';
    }
}
