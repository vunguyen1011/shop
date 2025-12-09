package com.project.shop.Service.Interface;

import com.project.shop.DTO.Request.BulkAttributeIdRequest;
import com.project.shop.DTO.Response.CategoryAttributeResponse;

public interface ICategoryAttributeService {

    // Lấy thông tin Category kèm danh sách Attribute (Trả về 1 object duy nhất)
    CategoryAttributeResponse getAttributesByCategory(Integer categoryId);

    // Thêm 1 attribute -> Trả về dữ liệu mới nhất sau khi thêm
    CategoryAttributeResponse addAttributeToCategory(Integer categoryId, Integer attributeId);

    // Thêm nhiều attribute -> Trả về dữ liệu mới nhất sau khi thêm
    CategoryAttributeResponse addAttributesToCategoryByIds(BulkAttributeIdRequest request);

    // Xóa liên kết
    void removeAttributeFromCategory(Integer categoryId, Integer attributeId);
}