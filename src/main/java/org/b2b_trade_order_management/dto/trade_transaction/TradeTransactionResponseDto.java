package org.b2b_trade_order_management.dto.trade_transaction;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class TradeTransactionResponseDto {
    private Long id;

    private Long buyOrderId;
    private Long sellOrderId;

    private String productName;

    private BigDecimal tradedQuantity;
    private BigDecimal tradePrice;
    private BigDecimal totalAmount;

    private LocalDateTime tradeDate;
}
