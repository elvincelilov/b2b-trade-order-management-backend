package org.b2b_trade_order_management.dto.buy_order;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class BuyOrderRequestDto {
    private Long productId;
    private BigDecimal price;
    private BigDecimal quantity;
}
