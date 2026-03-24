package com.leanquiz.common.exception;

import lombok.Getter;

@Getter
public enum ErrorCode {
    // System Errors: 1000-1999
    UNCATEGORIZED(1001, "Uncategorized exception"),
    WRONG_ERROR_CODE_KEY(1002, "Wrong error code key"),
    VALIDATION_ERROR_CODE_KEY_NOT_FOUND(1003, "Validation error code key not found"),

    // User Errors: 2000-2999
    // Economy/ Item Errors: 3000-3999
    ITEM_NAME_INVALID(3000, "Item name is invalid"),
    ITEM_NAME_REQUIRED(3001, "Item name is required"),
    ITEM_PRICE_INVALID(3002, "Item price is invalid"),
    ITEM_PRICE_REQUIRED(3003, "Item price is required"),
    ITEM_IMAGE_URL_INVALID(3004, "Item image URL is invalid"),
    ITEM_TIER_INVALID(3005, "Item tier is invalid"),
    ITEM_NOT_FOUND(3007, "Item not found"),

    CHEST_NAME_INVALID(4000, "Chest name is invalid"),
    CHEST_NAME_REQUIRED(4001, "Chest name is required"),
    CHEST_PRICE_INVALID(4002, "Chest price is invalid"),
    CHEST_PRICE_REQUIRED(4003, "Chest price is required"),
    CHEST_NOT_FOUND(4007, "Chest not found"),
    CHEST_TOTAL_DROP_QTY_REQUIRED(4004, "Chest total drop quantity is required"),
    CHEST_TOTAL_DROP_QTY_INVALID(4005, "Chest total drop quantity is invalid"),

    CHEST_ITEM_CHEST_ID_REQUIRED(5000, "Chest ID is required"),
    CHEST_ITEM_ITEM_ID_REQUIRED(5001, "Chest item - Item ID is required"),
    CHEST_ITEM_DROP_RATE_REQUIRED(5002, "Chest item drop rate is required"),
    CHEST_ITEM_MIN_DROP_QTY_INVALID(5003, "Chest item minimum drop quantity is invalid"),
    CHEST_ITEM_MAX_DROP_QTY_INVALID(5004, "Chest item maximum drop quantity is invalid"),
    CHEST_ITEM_MIN_DROP_QTY_REQUIRED(5005, "Chest item minimum drop quantity is required"),
    CHEST_ITEM_MAX_DROP_QTY_REQUIRED(5006, "Chest item maximum drop quantity is required"),
    CHEST_ITEM_NOT_FOUND(5007, "Chest item not found"),
    CHEST_ITEM_DROP_RATE_INVALID(5008, "Chest item drop rate is invalid"),

    ITEM_TYPE_NAME_INVALID(6000, "Item type name is invalid"),
    ITEM_TYPE_NAME_REQUIRED(6001, "Item type name is required"),
    ITEM_TYPE_NOT_FOUND(6007, "Item type not found"),

    USER_ITEM_ITEM_ID_REQUIRED(7001, "Item ID is required"),
    USER_ITEM_USER_ID_REQUIRED(7002, "User ID is required"),
    USER_ITEM_QUANTITY_INVALID(7003, "User item quantity is invalid"),
    USER_ITEM_QUANTITY_REQUIRED(7004, "User item quantity is required"),
    USER_ITEM_NOT_FOUND(7007, "User item not found"),

    USER_NOT_FOUND(8007, "User not found"),
    USER_ID_REQUIRED(8001, "User ID is required"),
    ITEM_ID_REQUIRED(8002, "Item ID is required"),
    CHEST_ID_REQUIRED(8003, "Chest ID is required"),

    // Competitive module not found errors: 9000+
    MATCH_MODE_NOT_FOUND(9007, "Match mode not found"),
    MATCH_MODE_NAME_REQUIRED(9000, "Match mode name is required"),
    MATCH_MODE_NAME_INVALID(9001, "Match mode name is invalid"),

    MATCH_PARTICIPANT_NOT_FOUND(10001, "Match participant not found"),
    MATCH_PARTICIPANT_SCORE_INVALID(10002, "Match participant score is invalid"),
    MATCH_PARTICIPANT_ELO_CHANGE_INVALID(10003, "Match participant elo change is invalid"),
    MATCH_PARTICIPANT_MATCH_ROOM_ID_REQUIRED(10004, "Match participant match room ID is required"),
    MATCH_PARTICIPANT_USER_ID_REQUIRED(10005, "Match participant user ID is required"),

    MATCH_QUESTION_NOT_FOUND(11001, "Match question not found"),
    MATCH_QUESTION_MATCH_ROOM_ID_REQUIRED(11002, "Match question match room ID is required"),
    MATCH_QUESTION_QUESTION_ID_REQUIRED(11003, "Match question question ID is required"),

    MATCH_ROOM_NOT_FOUND(12001, "Match room not found"),

    H2H_STAT_NOT_FOUND(13001, "H2H stat not found"),
    H2H_STAT_SCORE_USER1_INVALID(13002, "H2H stat score for user 1 is invalid"),
    H2H_STAT_SCORE_USER2_INVALID(13003, "H2H stat score for user 2 is invalid")

    ;

    private final int code;
    private final String message;

    ErrorCode(int code, String message) {
        this.code = code;
        this.message = message;
    }
}
