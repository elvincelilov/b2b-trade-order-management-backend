package org.b2b_trade_order_management.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@Table(name="products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;
    @Column(unique = true, nullable = false)
    private String productCode;   // TRD-001

    @Column(nullable = false)
    private String productName;

    private String category;

    private String unit;          // KG, TON, PCS

    @Column(nullable = false)
    private BigDecimal basePrice;

    private String description;

    private boolean active = true;

    private boolean deleted = false;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
