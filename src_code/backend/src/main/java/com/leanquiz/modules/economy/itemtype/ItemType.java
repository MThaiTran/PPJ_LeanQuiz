package com.leanquiz.modules.economy.itemtype;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import com.leanquiz.common.base.entity.AuditableEntity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "item_type")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ItemType extends AuditableEntity {

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "is_deleted")
    @Builder.Default
    private boolean isDeleted = false;
}
