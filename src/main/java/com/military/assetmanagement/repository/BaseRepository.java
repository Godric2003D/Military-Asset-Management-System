package com.military.assetmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.military.assetmanagement.entity.Base;

@Repository
public interface BaseRepository extends JpaRepository<Base, Long> {
}
