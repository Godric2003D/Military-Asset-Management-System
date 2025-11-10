package com.military.assetmanagement.repository;

import com.military.assetmanagement.entity.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {
    @Query("SELECT a FROM AuditLog a WHERE LOWER(a.actor) = LOWER(:actor) ORDER BY a.timestamp DESC")
    List<AuditLog> findByActorIgnoreCase(String actor);
}
