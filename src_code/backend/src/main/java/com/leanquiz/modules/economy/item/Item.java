package com.leanquiz.modules.economy.item;

import java.util.List;

import jakarta.persistence.*;

import com.leanquiz.common.base.entity.AuditableEntity;
import com.leanquiz.common.constants.StatusConstant;
import com.leanquiz.modules.economy.chestitem.ChestItem;
import com.leanquiz.modules.economy.itemtype.ItemType;
import com.leanquiz.modules.economy.useritem.UserItem;

import lombok.*;
import lombok.experimental.SuperBuilder;

@Table(name = "item")
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@SuperBuilder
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

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "item_type_id")
    private ItemType itemType;

    @Column(name = "status")
    @Builder.Default
    private String status = StatusConstant.STATUS_ACTIVE;

    @Column(name = "is_deleted")
    @Builder.Default
    private boolean isDeleted = false;

    @OneToMany(
            mappedBy = "item",
            cascade = {CascadeType.MERGE, CascadeType.PERSIST})
    private List<ChestItem> chestItems;

    @OneToMany(
            mappedBy = "item",
            cascade = {CascadeType.MERGE, CascadeType.PERSIST})
    private List<UserItem> userItems;
}
