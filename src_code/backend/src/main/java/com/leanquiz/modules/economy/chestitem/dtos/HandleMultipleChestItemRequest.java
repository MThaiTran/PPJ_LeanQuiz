package com.leanquiz.modules.economy.chestitem.dtos;

import java.util.List;

import jakarta.validation.Valid;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HandleMultipleChestItemRequest {

    @Valid
    private List<HandleChestItemRequest> chestItems;
}
