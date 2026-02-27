package com.project.shop.DTO.Request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductRequest {
    @NotBlank(message = "Tên sản phẩm không được để trống")
    private String name;
    private String description;
    @NotNull(message = "Giá sản phẩm không được để trống")
    @Min(value = 0, message = "Giá sản phẩm phải lớn hơn hoặc bằng 0")
    private Double price; // <-- Bổ sung cái này
    @NotNull(message = "Danh mục không được để trống")
    private Integer categoryId;
    @NotNull(message = "Thương hiệu không được để trống")
    private Integer brandId;
    private MultipartFile image; // <-- Thêm dòng này để hứng file ảnh đại diện
    private List<Integer> attributeValueIds; // Có thể null nếu SP không có thuộc tính
}