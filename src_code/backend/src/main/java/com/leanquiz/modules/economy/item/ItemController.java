package com.leanquiz.modules.economy.item;

import java.util.List;
import java.util.UUID;

import com.leanquiz.common.api.ApiResponse;
import org.springframework.web.bind.annotation.*;

import com.leanquiz.common.base.controller.BaseGenericCrudController;
import com.leanquiz.modules.economy.item.dtos.CreateItemRequest;
import com.leanquiz.modules.economy.item.dtos.ItemResponse;
import com.leanquiz.modules.economy.item.dtos.UpdateItemRequest;

@RestController
@RequestMapping(path = "/items")
public class ItemController
        extends BaseGenericCrudController<Item, UUID, ItemResponse, CreateItemRequest, UpdateItemRequest> {

    public ItemController(ItemService service) {
        super(service);
    }

    @GetMapping("/filter-by-item-type/{itemTypeId}")
    public ApiResponse<List<ItemResponse>> getAllItemByItemTypeId(@PathVariable("itemTypeId")  UUID itemTypeId){
        ApiResponse<List<ItemResponse>> response = new ApiResponse<>();
        response.setData(((ItemService)service).getAllItemByItemTypeId(itemTypeId));

        return response;
    }
}
