package com.project.shop.Controller;

import com.project.shop.DTO.Request.CategoryDTO;
import com.project.shop.DTO.Response.ApiResponse;
import com.project.shop.Model.Category;
import com.project.shop.Service.Interface.ICategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/categories")
public class CategoryController {
    private final ICategoryService categoryService;
    @PostMapping
    public ApiResponse<Category> create(@RequestBody CategoryDTO request) {

        return ApiResponse.<Category>builder()
                .message("Category created successfully")
                .result(categoryService.createCategory(request))
                .build();
    }
    // 3. Get All (Lấy tất cả)
    @GetMapping
    public ApiResponse<List<Category>> getAll() {
        return ApiResponse.<List<Category>>builder()
                .message("Lấy danh sách thành công")
                .result(categoryService.getAllCategories())
                .build();
    }

    // 4. Get By ID (Lấy chi tiết)
    @GetMapping("/{id}")
    public ApiResponse<Category> getById(@PathVariable Integer id) {
        return ApiResponse.<Category>builder()
                .message("Lấy thông tin danh mục thành công")
                .result(categoryService.getCategoryById(id))
                .build();
    }

    // 5. Update (Cập nhật)
    @PutMapping("/{id}")
    public ApiResponse<Category> update(@PathVariable Integer id, @RequestBody CategoryDTO request) {
        return ApiResponse.<Category>builder()
                .message("Cập nhật danh mục thành công")
                .result(categoryService.updateCategory(id, request))
                .build();
    }

    // 6. Delete (Xóa)
    @DeleteMapping("/{id}")
    public ApiResponse<String> delete(@PathVariable Integer id) {
        categoryService.deleteCategory(id);
        return ApiResponse.<String>builder()
                .message("Xóa danh mục thành công")
                .result("Đã xóa danh mục có ID: " + id) // Trả về thông báo string
                .build();
    }

    // 7. Get Children (Lấy danh mục con) - API chuẩn RESTful
    // URL ví dụ: /api/categories/1/children (Lấy con của danh mục số 1)
    @GetMapping("/{id}/children")
    public ApiResponse<List<Category>> getChildren(@PathVariable Integer id) {
        return ApiResponse.<List<Category>>builder()
                .message("Lấy danh mục con thành công")
                .result(categoryService.findByParentId(id))
                .build();
    }
}
