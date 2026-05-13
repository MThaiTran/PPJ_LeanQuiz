package com.leanquiz.modules.economy.item;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import com.leanquiz.common.base.entity.AuditableEntity;
import com.leanquiz.common.constants.StatusConstant;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Table(name = "item")
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Item extends AuditableEntity {

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "description")
    private String description;

    @Column(name = "price", nullable = false)
    private int price;

    @Column(name = "image_url")
    private String imageUrl;

    @Column(name = "tier")
    @Builder.Default
    private int tier = 1;

    @Column(name = "item_type_id")
    private UUID itemTypeId;

    @Column(name = "status")
    @Builder.Default
    private String status = StatusConstant.STATUS_ACTIVE;

    @Column(name = "is_deleted")
    @Builder.Default
    private boolean isDeleted = false;
}
