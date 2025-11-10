package com.military.assetmanagement.repository;

import com.military.assetmanagement.entity.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface InventoryRepository extends JpaRepository<Inventory, Long> {

    List<Inventory> findByBaseId(Long baseId);

    @Query("SELECT COUNT(i) FROM Inventory i WHERE i.base.id = :baseId")
    int countByBase(@Param("baseId") Long baseId);

    @Query("SELECT COALESCE(SUM(i.openingBalance), 0) FROM Inventory i WHERE i.base.id = :baseId")
    int sumOpeningBalance(@Param("baseId") Long baseId);

    @Query("SELECT COALESCE(SUM(i.closingBalance), 0) FROM Inventory i WHERE i.base.id = :baseId")
    int sumClosingBalance(@Param("baseId") Long baseId);

    @Query("SELECT COALESCE(SUM(i.assigned), 0) FROM Inventory i WHERE i.base.id = :baseId")
    int sumAssigned(@Param("baseId") Long baseId);

    @Query("SELECT COALESCE(SUM(i.expended), 0) FROM Inventory i WHERE i.base.id = :baseId")
    int sumExpended(@Param("baseId") Long baseId);
}
