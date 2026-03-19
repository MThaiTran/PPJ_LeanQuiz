package com.leanquiz.modules.economy.economymanager;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.leanquiz.modules.economy.chest.ChestService;
import com.leanquiz.modules.economy.chestitem.ChestItemService;
import com.leanquiz.modules.economy.item.ItemService;
import com.leanquiz.modules.economy.itemtype.ItemTypeService;
import com.leanquiz.modules.economy.useritem.UserItemService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class EconomyManagerService {

    private final ChestItemService chestItemService;
    private final ChestService chestService;
    private final ItemService itemService;
    private final ItemTypeService itemTypeService;
    private final UserItemService userItemService;

    public void openOneChest(UUID chestId, UUID userId) {
        /*
        // Drop item from chest
        // 1. Get chest by id

        // 2. Get chest items by chest id
        select ci.item_id, ci.drop_rate, ci.min_drop_quantity, ci.max_drop_quantity
        from chest as c
        join chest_item as ci
        on c.id = ci.chest_id
        where c.id = '72a5b0f0-aa40-42c4-82e9-65b3f2341acf'
        ;
        // Sum of all drop rate of items in chest must be 100%
        // If not, we will drop with another strategy

        // Randomly get item based on drop rate
        // Randomly get item's quantity based on (min, max) quantity of drop
        // 3. Get items by item ids

         */
    }
}
