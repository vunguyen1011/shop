package com.project.shop.DTO.Response;

import com.project.shop.Model.Attribute;
import com.project.shop.Model.Category;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class CategoryAttributeResponse {
    private Category category;
    private List<Attribute> attributes;
}
