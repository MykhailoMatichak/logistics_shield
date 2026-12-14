package com.petproject.logistics_shield.persistence.repository;

import com.petproject.logistics_shield.persistence.entity.Item;
import com.petproject.logistics_shield.persistence.entity.Warehouse;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface WarehouseRepository extends JpaRepository<Warehouse, UUID> {
}
