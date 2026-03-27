package com.leanquiz.modules.economy.item;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.leanquiz.common.api.ApiResponse;
import com.leanquiz.common.base.controller.BaseGenericCrudController;
import com.leanquiz.modules.economy.item.dtos.CreateItemRequest;
import com.leanquiz.modules.economy.item.dtos.DetailItemResponse;
import com.leanquiz.modules.economy.item.dtos.SimpleItemResponse;
import com.leanquiz.modules.economy.item.dtos.UpdateItemRequest;

@RestController
@RequestMapping(path = "/items")
public class ItemController
        extends BaseGenericCrudController<Item, UUID, SimpleItemResponse, CreateItemRequest, UpdateItemRequest> {

    public ItemController(ItemService service) {
        super(service);
    }

    @GetMapping("/filter-by-item-type/{itemTypeId}")
    public ResponseEntity<ApiResponse<List<SimpleItemResponse>>> getAllItemByItemTypeId(
            @PathVariable("itemTypeId") UUID itemTypeId) {
        ApiResponse<List<SimpleItemResponse>> response = new ApiResponse<>();
        response.setData(((ItemService) service).getAllItemByItemTypeId(itemTypeId));

        return ResponseEntity.ok(response);
    }

    @GetMapping("/with-detail")
    public ResponseEntity<ApiResponse<List<DetailItemResponse>>> getAllItemWithDetail() {
        ApiResponse<List<DetailItemResponse>> response = new ApiResponse<>();
        response.setData(((ItemService) service).getAllItemWithDetail());

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}/with-detail")
    public ResponseEntity<ApiResponse<DetailItemResponse>> getItemWithDetailById(@PathVariable("id") UUID id) {
        ApiResponse<DetailItemResponse> response = new ApiResponse<>();
        response.setData(((ItemService) service).getItemWithDetailById(id));

        return ResponseEntity.ok(response);
    }
}
