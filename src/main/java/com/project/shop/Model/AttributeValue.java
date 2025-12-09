    package com.project.shop.Model;

    import jakarta.persistence.*;
    import lombok.*;

    @Entity
    @Table(name = "attribute_values")
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public class AttributeValue {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Integer id;

        // Liên kết ngược về Attribute cha (VD: Đây là giá trị của "Độ phân giải")
        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "attribute_id", nullable = false)
        private Attribute attribute;

        @Column(nullable = false)
        private String value; // Ví dụ: "4K", "Full HD"
    }