package org.b2b_trade_order_management.dto.product;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductRequestDto {
    private String productCode;
    private String productName;
    private String category;
    private String unit;
    private BigDecimal basePrice;
    private String description;
}
