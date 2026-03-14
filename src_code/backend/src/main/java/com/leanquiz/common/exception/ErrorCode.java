package com.leanquiz.common.exception;

import lombok.Getter;

@Getter
public enum ErrorCode {
    // System Errors: 1000-1999
    UNCATEGORIZED(1001, "Uncategorized exception"),
    WRONG_ERROR_CODE_KEY(1002, "Wrong error code key"),

    // User Errors: 2000-2999
    // Economy/ Item Errors: 3000-3999
    ITEM_NAME_INVALID(3000, "Item name is invalid"),
    ITEM_NAME_REQUIRED(3001, "Item name is required"),
    ITEM_PRICE_INVALID(3002, "Item price is invalid"),
    ITEM_PRICE_REQUIRED(3003, "Item price is required"),
    ITEM_IMAGE_URL_INVALID(3004, "Item image URL is invalid"),
    ITEM_TIER_INVALID(3005, "Item tier is invalid"),
    ITEM_NOT_FOUND(3007, "Item not found"),
    ITEM_TYPE_NOT_FOUND(3008, "Item type not found"),
    CHEST_NOT_FOUND(3009, "Chest not found"),
    CHEST_ITEM_NOT_FOUND(3010, "Chest item not found"),
    USER_ITEM_NOT_FOUND(3011, "User item not found");

    private int code;
    private String message;

    ErrorCode(int code, String message) {
        this.code = code;
        this.message = message;
    }
}
