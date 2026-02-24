package org.b2b_trade_order_management.dto.trade_transaction;

import lombok.Data;

@Data
public class MatchRequestDto {
    private Long buyOrderId;
    private Long sellOrderId;
}
