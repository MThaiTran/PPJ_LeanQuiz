package com.leanquiz.modules.economy.Item;

import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import com.leanquiz.common.base.BaseEntity;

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
public class Item extends BaseEntity {
    private String name;
    private String description;
    private int price;
    private String imageUrl;
    private int tier;
    private UUID itemTypeId;
}
