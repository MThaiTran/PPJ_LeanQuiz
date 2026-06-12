package com.leanquiz.common.exception;

import lombok.Getter;

@Getter
public enum ErrorCode {
    // System Errors: 1000-1999
    UNCATEGORIZED(1001, "Uncategorized exception"),
    WRONG_ERROR_CODE_KEY(1002, "Wrong error code key"),
    VALIDATION_ERROR_CODE_KEY_NOT_FOUND(1003, "Validation error code key not found"),
    INVALID_FLAG(1004, "Invalid flag"),

    // User Errors: 2000-2999

    // --- Economy Errors: 3000-3999 ---

    // --- Item Errors: 3000-3099 ---
    ITEM_NAME_INVALID(3000, "Item name is invalid"),
    ITEM_NAME_REQUIRED(3001, "Item name is required"),
    ITEM_PRICE_INVALID(3002, "Item price is invalid"),
    ITEM_PRICE_REQUIRED(3003, "Item price is required"),
    ITEM_IMAGE_URL_INVALID(3004, "Item image URL is invalid"),
    ITEM_TIER_INVALID(3005, "Item tier is invalid"),
    ITEM_ITEM_TYPE_ID_REQUIRED(3006, "Item type ID is required"),
    ITEM_NOT_FOUND(3007, "Item not found"),

    // --- Chest Errors: 3100-3199 ---
    CHEST_NAME_INVALID(3100, "Chest name is invalid"),
    CHEST_NAME_REQUIRED(3101, "Chest name is required"),
    CHEST_PRICE_INVALID(3102, "Chest price is invalid"),
    CHEST_PRICE_REQUIRED(3103, "Chest price is required"),
    CHEST_TOTAL_DROP_QTY_REQUIRED(3104, "Chest total drop quantity is required"),
    CHEST_TOTAL_DROP_QTY_INVALID(3105, "Chest total drop quantity is invalid"),
    CHEST_NOT_FOUND(3106, "Chest not found"),

    // --- Chest Item Errors: 3200-3299 ---
    CHEST_ITEM_CHEST_ID_REQUIRED(3200, "Chest ID is required"),
    CHEST_ITEM_ITEM_ID_REQUIRED(3201, "Item ID is required"),
    CHEST_ITEM_DROP_RATE_REQUIRED(3202, "Chest item drop rate is required"),
    CHEST_ITEM_MIN_DROP_QTY_INVALID(3203, "Chest item minimum drop quantity is invalid"),
    CHEST_ITEM_MAX_DROP_QTY_INVALID(3204, "Chest item maximum drop quantity is invalid"),
    CHEST_ITEM_MIN_DROP_QTY_REQUIRED(3205, "Chest item minimum drop quantity is required"),
    CHEST_ITEM_MAX_DROP_QTY_REQUIRED(3206, "Chest item maximum drop quantity is required"),
    CHEST_ITEM_DROP_RATE_INVALID(3207, "Chest item drop rate is invalid"),
    CHEST_ITEM_NOT_FOUND(3208, "Chest item not found"),

    // --- Item Type Errors: 3300-3399 ---
    ITEM_TYPE_NAME_INVALID(3300, "Item type name is invalid"),
    ITEM_TYPE_NAME_REQUIRED(3301, "Item type name is required"),
    ITEM_TYPE_NOT_FOUND(3302, "Item type not found"),

    // --- User Item Errors: 3400-3499 ---
    USER_ITEM_ITEM_ID_REQUIRED(3400, "Item ID is required"),
    USER_ITEM_USER_ID_REQUIRED(3401, "User ID is required"),
    USER_ITEM_QUANTITY_INVALID(3402, "User item quantity is invalid"),
    USER_ITEM_QUANTITY_REQUIRED(3403, "User item quantity is required"),
    USER_ITEM_NOT_FOUND(3404, "User item not found"),

    // --- Common Economy Entity Errors: 3500-3599 ---
    USER_ID_REQUIRED(3500, "User ID is required"),
    ITEM_ID_REQUIRED(3501, "Item ID is required"),
    CHEST_ID_REQUIRED(3502, "Chest ID is required"),
    USER_NOT_FOUND(3503, "User not found"),

    // LMS Errors: 4000-4999
    LMS_QUESTION_CONTENT_REQUIRED(4000, "Question content is required"),
    LMS_QUESTION_TYPE_REQUIRED(4001, "Question type is required"),
    LMS_QUESTION_ANSWERS_REQUIRED(4002, "Question answers are required"),
    LMS_QUESTION_ANSWER_CONTENT_REQUIRED(4003, "Answer content is required"),
    LMS_QUESTION_NOT_FOUND(4004, "Question not found"),
    LMS_QUESTION_LEVEL_MINIMUM(4005, "Question level must be at least 0"),

    LMS_COURSE_NOT_FOUND(4104, "Course not found"),
    LMS_CHAPTER_NOT_FOUND(4204, "Chapter not found"),
    LMS_LESSON_NOT_FOUND(4304, "Lesson not found"),
    LMS_SUBJECT_NOT_FOUND(4404, "Subject not found"),
    ;

    ;
    private int code;
    private String message;

    ErrorCode(int code, String message) {
        this.code = code;
        this.message = message;
    }
}
