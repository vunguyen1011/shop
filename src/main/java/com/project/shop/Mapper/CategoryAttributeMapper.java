package com.project.shop.Mapper;

import com.project.shop.DTO.Response.CategoryAttributeResponse;
import com.project.shop.Model.Attribute;
import com.project.shop.Model.Category;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class CategoryAttributeMapper {
    // Mapper nhận vào Category và List<Attribute> riêng biệt
    public CategoryAttributeResponse toResponse(Category category, List<Attribute> attributes) {
        return CategoryAttributeResponse.builder()
                .category(category)
                .attributes(attributes)
                .build();
    }
}