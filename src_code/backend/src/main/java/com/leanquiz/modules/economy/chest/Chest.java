package com.leanquiz.modules.economy.chest;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import com.leanquiz.common.base.entity.AuditableEntity;
import com.leanquiz.common.constants.StatusConstant;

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

    @Column(name = "description")
    private String description;

    @Column(name = "price", nullable = false)
    private int price;

    @Column(name = "total_drop_quantity", nullable = false)
    @Builder.Default
    private int totalDropQuantity = 1;

    @Column(name = "status")
    @Builder.Default
    private String status = StatusConstant.STATUS_ACTIVE;

    @Column(name = "is_deleted")
    @Builder.Default
    private boolean isDeleted = false;
}
