package com.leanquiz.modules.economy.economymanager;

import java.util.*;

import org.springframework.stereotype.Service;

import com.leanquiz.modules.economy.chest.ChestService;
import com.leanquiz.modules.economy.chest.dtos.ChestResponse;
import com.leanquiz.modules.economy.chestitem.ChestItemService;
import com.leanquiz.modules.economy.chestitem.dtos.ChestItemResponse;
import com.leanquiz.modules.economy.economymanager.dtos.OpenChestRequest;
import com.leanquiz.modules.economy.economymanager.dtos.OpenedChestResultResponse;
import com.leanquiz.modules.economy.item.ItemService;
import com.leanquiz.modules.economy.itemtype.ItemTypeService;
import com.leanquiz.modules.economy.useritem.UserItemService;
import com.leanquiz.modules.economy.useritem.dtos.CreateUserItemRequest;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class EconomyManagerService {

    private final ChestItemService chestItemService;
    private final ChestService chestService;
    private final ItemService itemService;
    private final ItemTypeService itemTypeService;
    private final UserItemService userItemService;

    public OpenedChestResultResponse openOneChest(OpenChestRequest openChestRequest) {
        UUID chestId = openChestRequest.getChestId();
        UUID userId = openChestRequest.getUserId();

        List<ChestItemResponse> possibleDrops = chestItemService.getAllChestItemsByChestId(chestId);
        OpenedChestResultResponse lootResult = generateDrop(chestService.getOne(chestId), possibleDrops);

        userItemService.addMultipleItemsToUser(userId, lootResult);

        return lootResult;
    }

    private OpenedChestResultResponse generateDrop(ChestResponse chestResponse, List<ChestItemResponse> chestItems) {
        Map<UUID, Integer> droppedItems = new HashMap<>();
        int totalDropQuantity = chestResponse.getTotalDropQuantity();
        int possibleDropQuantity = totalDropQuantity;
        int droppedGems = 0;
        double MIN_THRESHOLD_FOR_GEM_DROP = 0.8;
        double MAX_THRESHOLD_FOR_GEM_DROP = 0.9;
        int gemPerDrop = (int) ((int) (chestResponse.getPrice() / totalDropQuantity)
                * (Math.random() * (MAX_THRESHOLD_FOR_GEM_DROP - MIN_THRESHOLD_FOR_GEM_DROP)
                        + MIN_THRESHOLD_FOR_GEM_DROP));

        while (possibleDropQuantity > 0) {
            ChestItemResponse rolledItem = rollForItem(chestItems);

            if (rolledItem == null) {

                droppedGems += gemPerDrop;
                possibleDropQuantity -= 1;
            } else {
                int minDropQuantity = rolledItem.getMinDropQuantity();
                int maxDropQuantity = rolledItem.getMaxDropQuantity();
                if (maxDropQuantity < minDropQuantity) {
                    int tmp = minDropQuantity;
                    minDropQuantity = maxDropQuantity;
                    maxDropQuantity = tmp;
                }
                int dropQuantity =
                        (int) (Math.random() * (maxDropQuantity - minDropQuantity + 1)) + minDropQuantity;

                if (possibleDropQuantity < dropQuantity) {
                    dropQuantity = possibleDropQuantity;
                }

                possibleDropQuantity -= dropQuantity;
                droppedItems.put(
                        rolledItem.getItemId(), droppedItems.getOrDefault(rolledItem.getItemId(), 0) + dropQuantity);
                // In this approach, item' s min and max drop quantity is only for one drop, not for total drop quantity
                // of item in chest. We can change this if we want
            }
        }

        return new OpenedChestResultResponse(droppedItems, droppedGems);
    }

    private ChestItemResponse rollForItem(List<ChestItemResponse> chestItems) {
        int index = 0;
        double randomNumber = Math.random();
        double accSumDropRate = 0.0;

        while (index < chestItems.size()
                && randomNumber > chestItems.get(index).getDropRate() + accSumDropRate
                && accSumDropRate <= 1.0) {
            accSumDropRate += chestItems.get(index).getDropRate();
            index++;
        }

        if (index == chestItems.size()) return null;
        return chestItems.get(index);
    }

}
