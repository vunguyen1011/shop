package com.project.shop.Mapper;

import com.project.shop.DTO.Request.AttributeDTO;
import com.project.shop.Model.Attribute;
import org.springframework.stereotype.Component;

@Component
public class AttributeMapper {
    public Attribute toEntity(AttributeDTO request) {
        Attribute attribute = new Attribute();
        attribute.setName(request.getName());
        attribute.setDataType(request.getDataType());
        attribute.setIsFilterable(request.getIsFilterable());
        return attribute;
    }
}
