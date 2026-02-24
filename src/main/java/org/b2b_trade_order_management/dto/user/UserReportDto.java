package org.b2b_trade_order_management.dto.user;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class UserReportDto {
    private BigDecimal totalVolume;
    private BigDecimal monthlyVolume;
    private Long totalTrades;
}
