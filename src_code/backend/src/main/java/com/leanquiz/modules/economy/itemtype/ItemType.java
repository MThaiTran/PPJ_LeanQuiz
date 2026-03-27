package com.leanquiz.modules.economy.itemtype;

import java.util.List;

import jakarta.persistence.*;

import com.leanquiz.common.base.entity.AuditableEntity;
import com.leanquiz.modules.economy.item.Item;

import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "item_type")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@SuperBuilder
public class ItemType extends AuditableEntity {

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "is_deleted")
    @Builder.Default
    private boolean isDeleted = false;

    @OneToMany(mappedBy = "itemType", cascade = {CascadeType.MERGE, CascadeType.PERSIST}, fetch = FetchType.LAZY)
    private List<Item> items;
}
