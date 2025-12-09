package com.project.shop.DTO.Request;

import jakarta.persistence.Column;
import lombok.Builder;
import lombok.Getter;

@Getter
public class AttributeDTO {

    private String name;
    private String dataType;
    private Boolean isFilterable ;
}
