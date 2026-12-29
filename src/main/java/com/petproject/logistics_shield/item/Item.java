package com.petproject.logistics_shield.item;

import com.petproject.logistics_shield.persistence.entity.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Setter
@Getter
public class Item extends BaseEntity {
    @NotBlank
    private String name; //not blank,
    private String description;
    @Positive
    private BigDecimal price;
    @Positive
    private int quantity;
    private String category;
    private String serialNumber;
    @Enumerated(EnumType.STRING) //wrong column type encountered in column
    private ItemStatus status;
    @Future
    private LocalDate expirationDate; //for medicaments

}
