package com.petproject.logistics_shield.item;

import com.petproject.logistics_shield.inventory.WarehouseStock;
import com.petproject.logistics_shield.persistence.entity.BaseEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Setter
@Getter
public class Item extends BaseEntity {
    @NotBlank
    private String name; //not blank,
    private String description;
    @Positive
    private BigDecimal price;
    private String category;
    private String serialNumber;
    @Enumerated(EnumType.STRING)
    private ItemStatus status;
    @Future
    private LocalDate expirationDate; //for medicaments
    @OneToMany(mappedBy = "item")
    private List<WarehouseStock> stocks = new ArrayList<>();

}
