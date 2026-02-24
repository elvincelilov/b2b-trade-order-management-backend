package org.b2b_trade_order_management.dto.order_book;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class OrderBookItemDto {
    private BigDecimal price;
    private BigDecimal quantity;
}
