package com.leanquiz.modules.economy.item.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class ItemFilter {
    private String search; // This search will find from name and item type name
    private Integer maxPrice;
}
