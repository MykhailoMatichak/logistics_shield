package com.petproject.logistics_shield.inventory;

import com.petproject.logistics_shield.item.Item;
import com.petproject.logistics_shield.persistence.entity.BaseEntity;
import com.petproject.logistics_shield.warehouse.Warehouse;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Entity
@Setter
@Getter
public class WarehouseStock extends BaseEntity {
    @ManyToOne
    @JoinColumn(name = "warehouse_id")
    private Warehouse warehouse;
    @ManyToOne
    @JoinColumn(name = "item_id")
    private Item item;
    @Positive
    private int quantity;
}
