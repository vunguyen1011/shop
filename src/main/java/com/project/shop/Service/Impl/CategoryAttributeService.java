package com.project.shop.Service.Impl;

import com.project.shop.DTO.Request.BulkAttributeIdRequest;
import com.project.shop.DTO.Response.CategoryAttributeResponse;
import com.project.shop.Exception.AppException;
import com.project.shop.Exception.ErrorCode;
import com.project.shop.Mapper.CategoryAttributeMapper;
import com.project.shop.Model.Attribute;
import com.project.shop.Model.Category;
import com.project.shop.Model.CategoryAttribute;
import com.project.shop.Repository.AttributeRepository;
import com.project.shop.Repository.CategoryAttributeRepository;
import com.project.shop.Repository.CategoryRepository;
import com.project.shop.Service.Interface.ICategoryAttributeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryAttributeService implements ICategoryAttributeService {

    private final CategoryAttributeRepository categoryAttributeRepository;
    private final CategoryRepository categoryRepository;
    private final AttributeRepository attributeRepository;
    private final CategoryAttributeMapper categoryAttributeMapper;

    // 1. Lấy chi tiết Category + List Attribute (Tối ưu query)
    @Override
    public CategoryAttributeResponse getAttributesByCategory(Integer categoryId) {
        // Bước 1: Lấy Category (Tốn 1 Query)
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOT_FOUND));

        // Bước 2: Lấy danh sách Attribute trực tiếp (Tốn 1 Query)
        List<Attribute> attributes = categoryAttributeRepository.findAttributesByCategoryId(categoryId);

        // Bước 3: Map ra DTO (Không tốn query nào nữa)
        return categoryAttributeMapper.toResponse(category, attributes);
    }

    // 2. Thêm 1 thuộc tính lẻ
    @Override
    @Transactional
    public CategoryAttributeResponse addAttributeToCategory(Integer categoryId, Integer attributeId) {
        // Logic thêm
        if (categoryAttributeRepository.existsByCategoryIdAndAttributeId(categoryId, attributeId)) {
            throw new AppException(ErrorCode.ATTRIBUTE_ALREADY_EXISTS);
        }

        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOT_FOUND));

        Attribute attribute = attributeRepository.findById(attributeId)
                .orElseThrow(() -> new AppException(ErrorCode.ATTRIBUTE_NOT_FOUND));

        CategoryAttribute link = new CategoryAttribute();
        link.setCategory(category);
        link.setAttribute(attribute);
        categoryAttributeRepository.save(link);

        // Return: Gọi lại hàm get để trả về dữ liệu đầy đủ nhất
        return getAttributesByCategory(categoryId);
    }

    // 3. Thêm nhiều thuộc tính (Bulk) - Logic Idempotency
    @Override
    @Transactional
    public CategoryAttributeResponse addAttributesToCategoryByIds(BulkAttributeIdRequest request) {
        Integer categoryId = request.getCategoryId();

        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOT_FOUND));

        for (Integer attrId : request.getAttributeIds()) {
            // Kiểm tra xem liên kết đã có chưa (Tối ưu: Tìm Link trước)
            var existingLink = categoryAttributeRepository.findByCategoryIdAndAttributeId(categoryId, attrId);

            if (existingLink.isPresent()) {
                continue; // Đã có thì bỏ qua
            }

            // Chưa có thì tìm Attribute để tạo mới
            Attribute attribute = attributeRepository.findById(attrId)
                    .orElseThrow(() -> new AppException(ErrorCode.ATTRIBUTE_NOT_FOUND));

            CategoryAttribute link = new CategoryAttribute();
            link.setCategory(category);
            link.setAttribute(attribute);
            categoryAttributeRepository.save(link);
        }

        // Return: Gọi lại hàm get để trả về danh sách đầy đủ sau khi thêm
        return getAttributesByCategory(categoryId);
    }

    // 4. Xóa liên kết
    @Override
    @Transactional
    public void removeAttributeFromCategory(Integer categoryId, Integer attributeId) {
        if (!categoryAttributeRepository.existsByCategoryIdAndAttributeId(categoryId, attributeId)) {
            throw new AppException(ErrorCode.ATTRIBUTE_NOT_FOUND);
        }
        categoryAttributeRepository.deleteByCategoryIdAndAttributeId(categoryId, attributeId);
    }
}