package org.b2b_trade_order_management.dto.product;

import lombok.Data;
import org.springframework.boot.convert.DataSizeUnit;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class ProductResponseDto {
    private Long id;
    private String productCode;
    private String productName;
    private String category;
    private String unit;
    private BigDecimal basePrice;
    private boolean active;
    private LocalDateTime createdAt;
}
