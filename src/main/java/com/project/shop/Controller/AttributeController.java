package com.project.shop.Controller;

import com.project.shop.DTO.Request.AttributeDTO;
import com.project.shop.DTO.Response.ApiResponse;
import com.project.shop.Model.Attribute;
import com.project.shop.Service.Interface.IAttributeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/attributes")
@RequiredArgsConstructor
public class AttributeController {
    private final IAttributeService attributeService;
    @GetMapping
    public ApiResponse<List<Attribute>> getAll() {
        return ApiResponse.<List<Attribute>>builder()
                .message("Lấy danh sách thuộc tính thành công")
                .result(attributeService.getAllAttributes())
                .build();
    }
    @GetMapping("/{id}")
    public ApiResponse<Attribute> getById(@PathVariable Integer id) {
        return ApiResponse.<Attribute>builder()
                .message("Lấy chi tiết thuộc tính thành công")
                .result(attributeService.getAttributeById(id))
                .build();
    }
    @GetMapping("/search")
    public ApiResponse<List<Attribute>> search(@RequestParam String keyword) {
        return ApiResponse.<List<Attribute>>builder()
                .message("Tìm kiếm thuộc tính thành công")
                .result(attributeService.searchAttributes(keyword))
                .build();
    }

    @PostMapping
    public ApiResponse<Attribute> create(@RequestBody AttributeDTO request) {
        return ApiResponse.<Attribute>builder()
                .message("Tạo thuộc tính thành công")
                .result(attributeService.createAttribute(request))
                .build();
    }

    @PutMapping("/{id}")
    public ApiResponse<Attribute> update(@PathVariable Integer id, @RequestBody AttributeDTO request) {
        return ApiResponse.<Attribute>builder()
                .message("Cập nhật thuộc tính thành công")
                .result(attributeService.updateAttribute(id, request))
                .build();
    }

    @DeleteMapping("/{id}")
    public ApiResponse<String> delete(@PathVariable Integer id) {
        attributeService.deleteAttribute(id);
        return ApiResponse.<String>builder()
                .message("Xóa thuộc tính thành công")
                .result("Đã xóa thuộc tính có ID: " + id)
                .build();
    }
}