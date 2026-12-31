package com.petproject.logistics_shield.inventory;

import org.springframework.data.jpa.repository.JpaRepository;


import java.util.UUID;

public interface WarehouseStockRepository extends JpaRepository<WarehouseStock, UUID> {
}
