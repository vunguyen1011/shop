package com.project.shop.Controller;

import com.project.shop.DTO.Response.ApiResponse;
import com.project.shop.Model.BrandCategory;
import com.project.shop.Service.Interface.IBrandCategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/brands-categories")
@RequiredArgsConstructor
public class BrandCategoryController {

    private final IBrandCategoryService brandCategoryService;

    @PostMapping("/add")
    public ApiResponse<BrandCategory> addBrandToCategory(@RequestParam Integer brandId, @RequestParam Integer categoryId) {
        return ApiResponse.<BrandCategory>builder()
                .message("Thêm thương hiệu vào danh mục thành công")
                .result(brandCategoryService.addBrandToCategory(brandId, categoryId))
                .build();
    }

    @DeleteMapping("/remove")
    public ApiResponse<String> removeBrandFromCategory(@RequestParam Integer brandId, @RequestParam Integer categoryId) {
        brandCategoryService.removeBrandFromCategory(brandId, categoryId);
        return ApiResponse.<String>builder()
                .message("Gỡ thương hiệu khỏi danh mục thành công")
                .result("Đã gỡ thương hiệu ID " + brandId + " khỏi danh mục ID " + categoryId)
                .build();
    }

    @GetMapping("/category/{categoryId}")
    public ApiResponse<List<BrandCategory>> getBrandsByCategory(@PathVariable Integer categoryId) {
        return ApiResponse.<List<BrandCategory>>builder()
                .message("Lấy danh sách thương hiệu theo danh mục thành công")
                .result(brandCategoryService.getBrandsByCategoryId(categoryId))
                .build();
    }

    @GetMapping("/brand/{brandId}")
    public ApiResponse<List<BrandCategory>> getCategoriesByBrand(@PathVariable Integer brandId) {
        return ApiResponse.<List<BrandCategory>>builder()
                .message("Lấy danh sách danh mục theo thương hiệu thành công")
                .result(brandCategoryService.getCategoriesByBrandId(brandId))
                .build();
    }
}