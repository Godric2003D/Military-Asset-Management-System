package com.military.assetmanagement.repository;

import com.military.assetmanagement.entity.Request;
import com.military.assetmanagement.entity.RequestStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RequestRepository extends JpaRepository<Request, Long> {

    List<Request> findBySourceBaseId(Long baseId);
    List<Request> findByDestBaseId(Long baseId);
    List<Request> findByStatus(RequestStatus status);
}
