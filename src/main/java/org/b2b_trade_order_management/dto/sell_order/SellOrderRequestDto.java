package org.b2b_trade_order_management.dto.sell_order;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class SellOrderRequestDto {
    private Long productId;
    private BigDecimal price;
    private BigDecimal quantity;
}
