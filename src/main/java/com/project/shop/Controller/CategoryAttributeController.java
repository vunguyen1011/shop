package com.project.shop.Controller;

import com.project.shop.DTO.Request.BulkAttributeIdRequest;
import com.project.shop.DTO.Response.ApiResponse;
import com.project.shop.DTO.Response.CategoryAttributeResponse;
import com.project.shop.Service.Interface.ICategoryAttributeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/category-attributes")
@RequiredArgsConstructor
public class CategoryAttributeController {

    private final ICategoryAttributeService categoryAttributeService;

    // 1. Thêm nhiều (Bulk) - Trả về Object tổng hợp mới nhất
    @PostMapping("/add-bulk-ids")
    public ApiResponse<CategoryAttributeResponse> addAttributesToCategoryByIds(@RequestBody BulkAttributeIdRequest request) {
        return ApiResponse.<CategoryAttributeResponse>builder()
                .message("Liên kết danh sách thuộc tính thành công")
                .result(categoryAttributeService.addAttributesToCategoryByIds(request))
                .build();
    }

    // 2. Xóa liên kết
    @DeleteMapping("/remove")
    public ApiResponse<String> removeAttributeFromCategory(@RequestParam Integer categoryId, @RequestParam Integer attributeId) {
        categoryAttributeService.removeAttributeFromCategory(categoryId, attributeId);
        return ApiResponse.<String>builder()
                .message("Gỡ thuộc tính khỏi danh mục thành công")
                .result("Đã gỡ thuộc tính ID " + attributeId + " khỏi danh mục ID " + categoryId)
                .build();
    }

    // 3. Lấy chi tiết (Get) - Trả về Object tổng hợp
    @GetMapping("/category/{categoryId}")
    public ApiResponse<CategoryAttributeResponse> getAttributesByCategory(@PathVariable Integer categoryId) {
        return ApiResponse.<CategoryAttributeResponse>builder()
                .message("Lấy danh sách thuộc tính theo danh mục thành công")
                .result(categoryAttributeService.getAttributesByCategory(categoryId))
                .build();
    }

    // 4. Thêm lẻ 1 cái
    @PostMapping("/add")
    public ApiResponse<CategoryAttributeResponse> addAttributeToCategory(@RequestParam Integer categoryId, @RequestParam Integer attributeId) {
        return ApiResponse.<CategoryAttributeResponse>builder()
                .message("Thêm thuộc tính vào danh mục thành công")
                .result(categoryAttributeService.addAttributeToCategory(categoryId, attributeId))
                .build();
    }
}