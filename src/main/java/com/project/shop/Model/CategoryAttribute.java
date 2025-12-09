package com.project.shop.Model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
        name = "category_attributes",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"category_id", "attribute_id"}) // Chặn trùng lặp: Laptop chỉ add RAM 1 lần
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CategoryAttribute {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "attribute_id", nullable = false)
    private Attribute attribute;
}