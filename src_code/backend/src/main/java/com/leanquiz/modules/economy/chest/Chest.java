package com.leanquiz.modules.economy.chest;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import com.leanquiz.common.base.entity.AuditableEntity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "chest")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Chest extends AuditableEntity {

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "description", nullable = true)
    private String description;

    @Column(name = "price", nullable = false)
    private int price;

    @Column(name = "total_drop_quantity", nullable = false)
    private int totalDropQuantity;

    @Column(name = "status", nullable = false)
    private String status;

    @Column(name = "is_deleted", nullable = false)
    private boolean isDeleted;
}
