package com.project.shop.Controller;

import com.project.shop.DTO.Request.BrandDTO;
import com.project.shop.DTO.Response.ApiResponse;
import com.project.shop.Model.Brand;
import com.project.shop.Service.Interface.IBrandService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/brands")
@RequiredArgsConstructor
public class BrandController {

    private final IBrandService brandService;

    // 1. Lấy tất cả thương hiệu
    @GetMapping
    public ApiResponse<List<Brand>> getAll() {
        return ApiResponse.<List<Brand>>builder()
                .message("Lấy danh sách thương hiệu thành công")
                .result(brandService.getAllBrands())
                .build();
    }

    // 2. Lấy chi tiết thương hiệu theo ID
    @GetMapping("/{id}")
    public ApiResponse<Brand> getById(@PathVariable Integer id) {
        return ApiResponse.<Brand>builder()
                .message("Lấy thông tin thương hiệu thành công")
                .result(brandService.getBrandById(id))
                .build();
    }

    // 3. Tạo mới thương hiệu
    @PostMapping
    public ApiResponse<Brand> create(@RequestBody BrandDTO request) {
        return ApiResponse.<Brand>builder()
                .message("Tạo thương hiệu thành công")
                .result(brandService.createBrand(request))
                .build();
    }

    // 4. Cập nhật thương hiệu
    @PutMapping("/{id}")
    public ApiResponse<Brand> update(@PathVariable Integer id, @RequestBody BrandDTO request) {
        return ApiResponse.<Brand>builder()
                .message("Cập nhật thương hiệu thành công")
                .result(brandService.updateBrand(id, request))
                .build();
    }

    // 5. Xóa thương hiệu
    @DeleteMapping("/{id}")
    public ApiResponse<String> delete(@PathVariable Integer id) {
        brandService.deleteBrand(id);
        return ApiResponse.<String>builder()
                .message("Xóa thương hiệu thành công")
                .result("Đã xóa thương hiệu có ID: " + id)
                .build();
    }
}