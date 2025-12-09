package com.project.shop.Exception;

public enum ErrorCode {
    USER_NOT_FOUND(1001, "User not found"),
    CATEGORY_NOT_FOUND(1101,"Category not found"),
    CATEGPRY_IS_OWN_PARENT(1103, "Category is own parent"),
    CATEGORY_ALREADY_EXISTS(1102, "Category exists"),
    BRAND_NOT_FOUND(1203," Brand not found"),
    BRAND_ALREADY_EXISTS(1204," Brand exists"),
    ATTRIBUTE_NOT_FOUND(1301," Attribute not found"),
    ATTRIBUTE_ALREADY_EXISTS(1302," Attribute exists"),
    BRAND_CATEGORY_ALREADY_EXISTS(1404," Brand-Category association already exists");
    private final int code;
    private final String message;
    ErrorCode(int code, String message) {
        this.code = code;
        this.message = message;
    }

    // Các phương thức getter
    public int getCode() {
        return code;
    }
    public String getMessage() {
        return message;
    }
}
