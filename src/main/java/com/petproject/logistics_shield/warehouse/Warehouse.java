package com.petproject.logistics_shield.warehouse;
import com.petproject.logistics_shield.persistence.entity.BaseEntity;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class Warehouse extends BaseEntity {
    private String name;
    private String address;
    private String description;
}
