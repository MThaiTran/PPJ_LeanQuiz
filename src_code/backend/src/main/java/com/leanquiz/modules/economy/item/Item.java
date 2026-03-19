package com.leanquiz.modules.economy.item;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import com.leanquiz.common.base.entity.AuditableEntity;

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

    @Column(name = "description", nullable = true)
    private String description;

    @Column(name = "price", nullable = false)
    private int price;

    @Column(name = "image_url", nullable = true)
    private String imageUrl;

    @Column(name = "tier", nullable = false)
    private int tier;

    @Column(name = "item_type_id", nullable = true)
    private UUID itemTypeId;

    @Column(name = "status", nullable = false)
    private String status;

    @Column(name = "is_deleted", nullable = false)
    private boolean isDeleted;
}
