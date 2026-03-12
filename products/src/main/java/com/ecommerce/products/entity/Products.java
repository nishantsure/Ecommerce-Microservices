package com.ecommerce.products.entity;

import com.ecommerce.products.enums.ProductStatus;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name="products")
@Getter@Setter@ToString@AllArgsConstructor@NoArgsConstructor
public class Products extends BaseEntity{

    @Id
    @GeneratedValue
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "name", nullable = false, length = 150)
    private String name;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "price", nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Column(name = "stock", nullable = false)
    private Integer stock;

    /* ---------------- Relationships ---------------- */

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = false)
    private Categories category;

    /* ---------------- Status ---------------- */

    @Column(name = "status", length = 20)
    @Enumerated(EnumType.STRING)
//    private String status = "ACTIVE";
    private ProductStatus status = ProductStatus.ACTIVE;
}
