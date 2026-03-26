package com.leanquiz.modules.economy.itemtype;

import com.leanquiz.modules.economy.item.Item;
import jakarta.persistence.*;

import com.leanquiz.common.base.entity.AuditableEntity;

import lombok.*;

import java.util.List;

@Entity
@Table(name = "item_type")
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class ItemType extends AuditableEntity {

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "is_deleted")
    @Builder.Default
    private boolean isDeleted = false;

    @OneToMany(mappedBy = "itemType", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Item> items;
}
