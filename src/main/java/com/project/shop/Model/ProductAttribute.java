package com.project.shop.Model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
        name = "product_attributes",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"product_id", "attribute_value_id"}) // Chặn trùng: Dell XPS không thể có 2 lần ram 8GB
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductAttribute {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "attribute_value_id", nullable = false)
    private AttributeValue attributeValue; // Link tới giá trị cụ thể (VD: ID của "8GB")
}