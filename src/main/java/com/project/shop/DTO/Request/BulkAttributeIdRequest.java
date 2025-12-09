package com.project.shop.DTO.Request;

import lombok.Data;
import java.util.List;

@Data
public class BulkAttributeIdRequest {
    private Integer categoryId;
    private List<Integer> attributeIds; // Frontend gửi lên: [1, 5, 99]
}