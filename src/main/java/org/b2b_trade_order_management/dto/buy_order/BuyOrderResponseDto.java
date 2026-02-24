package org.b2b_trade_order_management.dto.buy_order;

import lombok.Data;
import org.b2b_trade_order_management.entity.OrderStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class BuyOrderResponseDto {
    private Long id;
    private String productName;
    private BigDecimal price;
    private BigDecimal quantity;
    private BigDecimal remainingQuantity;
    private OrderStatus status;
    private LocalDateTime createdAt;
}
