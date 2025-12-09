package com.project.shop.Model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(nullable = false)
    private String name;
    @Column(columnDefinition = "TEXT") // Sử dụng TEXT để lưu mô tả dài
    private String description;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private Category category;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "brand_id")
    private Brand brand;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "image_id")
    private Image image;

    // --- CÁC TRƯỜNG KHÁC ---

    @Column(name = "total_sold")
    @Builder.Default
    private Integer totalSold = 0; // Mặc định số lượng bán là 0

    @Column(name = "is_active")
    @Builder.Default
    private Boolean isActive = true; // Mặc định là đang hoạt động
}