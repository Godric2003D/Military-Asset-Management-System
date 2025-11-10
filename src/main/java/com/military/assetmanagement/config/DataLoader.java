package com.military.assetmanagement.config;

import org.springframework.context.annotation.Profile;
import com.military.assetmanagement.entity.*;
import com.military.assetmanagement.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;

@Profile("dev")
@Component
public class DataLoader implements CommandLineRunner {

    private final EquipmentTypeRepository equipmentTypeRepository;
    private final EquipmentRepository equipmentRepository;
    private final BaseRepository baseRepository;
    private final InventoryRepository inventoryRepository;

    public DataLoader(EquipmentTypeRepository equipmentTypeRepository,
                      EquipmentRepository equipmentRepository,
                      BaseRepository baseRepository,
                      InventoryRepository inventoryRepository) {
        this.equipmentTypeRepository = equipmentTypeRepository;
        this.equipmentRepository = equipmentRepository;
        this.baseRepository = baseRepository;
        this.inventoryRepository = inventoryRepository;
    }

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        System.out.println("\n🚀 Initializing Military Asset Database for Indian Army Commands...\n");

        EquipmentType weapons = new EquipmentType("Weapon", "Firearms and small arms");
        EquipmentType vehicles = new EquipmentType("Vehicle", "Military transport and combat vehicles");
        EquipmentType ammo = new EquipmentType("Ammunition", "Bullets and shells");
        EquipmentType protective = new EquipmentType("Protective Gear", "Body armor and helmets");
        EquipmentType medical = new EquipmentType("Medical", "First-aid and survival equipment");

        equipmentTypeRepository.saveAll(List.of(weapons, vehicles, ammo, protective, medical));

        Equipment vandal = new Equipment("Vandal", 95000.0, 2000.0, "Active", weapons);
        Equipment phantom = new Equipment("Phantom", 90000.0, 2000.0, "Active", weapons);
        Equipment vector = new Equipment("Vector", 85000.0, 1800.0, "Active", weapons);
        Equipment operator = new Equipment("Operator", 150000.0, 3000.0, "Active", weapons);
        Equipment marshal = new Equipment("Marshal", 130000.0, 3000.0, "Active", weapons);
        Equipment m416 = new Equipment("M416", 110000.0, 2500.0, "Active", weapons);

        Equipment tataLSV = new Equipment("Tata LSV", 1800000.0, 8000.0, "Active", vehicles);
        Equipment bmp2 = new Equipment("BMP-2 Vehicle", 25000000.0, 15000.0, "Active", vehicles);
        Equipment scorpio = new Equipment("Mahindra Scorpio 4×4", 1500000.0, 5000.0, "Active", vehicles);

        Equipment round762 = new Equipment("7.62×39mm Round", 60.0, 10.0, "Active", ammo);
        Equipment round556 = new Equipment("5.56×45mm Round", 50.0, 10.0, "Active", ammo);
        Equipment round962 = new Equipment("9.62mm Sniper Round", 80.0, 20.0, "Active", ammo);

        Equipment helmet = new Equipment("Ballistic Helmet Level IIIA", 12000.0, 500.0, "Active", protective);
        Equipment plate = new Equipment("Plate Carrier Level IV", 25000.0, 800.0, "Active", protective);
        Equipment ifak = new Equipment("IFAK Kit", 4000.0, 300.0, "Active", medical);
        Equipment tourniquet = new Equipment("Tourniquet CAT", 2000.0, 200.0, "Active", medical);

        equipmentRepository.saveAll(List.of(
                vandal, phantom, vector, operator, marshal, m416,
                tataLSV, bmp2, scorpio,
                round762, round556, round962,
                helmet, plate, ifak, tourniquet
        ));

        Base northern = new Base("Northern Command", "Udhampur, J&K", "Lt. Gen. M. K. Kaul", 650.0);
        Base western = new Base("Western Command", "Chandimandir, Haryana", "Lt. Gen. R. K. Puri", 250.0);
        Base eastern = new Base("Eastern Command", "Kolkata, West Bengal", "Lt. Gen. Debayan Ray", 1500.0);
        Base southern = new Base("Southern Command", "Pune, Maharashtra", "Lt. Gen. A. S. Menon", 1200.0);
        Base central = new Base("Central Command", "Lucknow, Uttar Pradesh", "Lt. Gen. D. S. Negi", 500.0);
        Base southwestern = new Base("South Western Command", "Jaipur, Rajasthan", "Lt. Gen. P. K. Singh", 350.0);

        baseRepository.saveAll(List.of(northern, western, eastern, southern, central, southwestern));

        List<Base> allBases = baseRepository.findAll();
        List<Equipment> allEquipment = equipmentRepository.findAll();

        Map<String, Integer> defaultCounts = Map.of(
                "Weapon", 50,
                "Vehicle", 5,
                "Ammunition", 2000,
                "Protective Gear", 100,
                "Medical", 50
        );

        int totalEntries = 0;
        for (Base base : allBases) {
            for (Equipment eq : allEquipment) {
                String type = eq.getEquipmentType().getName();
                int opening = defaultCounts.getOrDefault(type, 10);
                if ("Vehicle".equalsIgnoreCase(type)) {
                    opening = Math.max(2, opening / 2);
                } else if ("Ammunition".equalsIgnoreCase(type)) {
                    if (eq.getName().contains("9.62"))
                        opening = 500;
                }

                Inventory inv = new Inventory(base, eq, opening);
                inv.setPurchases(0);
                inv.setTransferIn(0);
                inv.setTransferOut(0);
                inv.setAssigned(0);
                inv.setExpended(0);
                inv.updateClosingBalance();
                inventoryRepository.save(inv);
                totalEntries++;
            }
        }

        System.out.println("\n✅ Seeded inventory for all " + allBases.size() +
                " bases with " + allEquipment.size() + " equipment types each.");
        System.out.println("   → Total Inventory Records Created: " + totalEntries);
        System.out.println("\n👑 Eastern Command under your leadership is operational, Commander Debayan!\n");
    }
}
