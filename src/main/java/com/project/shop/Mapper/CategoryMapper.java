package com.project.shop.Mapper;

import com.project.shop.DTO.Request.CategoryDTO;
import com.project.shop.Model.Category;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapper {
    public Category toEntity(CategoryDTO request) {
        Category category = new Category();
        category.setName(request.getName());
        category.setParentId(request.getParentId());
        return category;
    }
}
