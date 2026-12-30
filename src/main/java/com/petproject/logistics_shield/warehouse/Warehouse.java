package com.petproject.logistics_shield.warehouse;

import com.petproject.logistics_shield.inventory.WarehouseStock;
import com.petproject.logistics_shield.persistence.entity.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class Warehouse extends BaseEntity {
    private String name;
    private String address;
    private String description;
    @OneToMany(mappedBy = "warehouse")
    private List<WarehouseStock> stocks = new ArrayList<>();
}
