package org.b2b_trade_order_management.dto.trade_transaction;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class AdminReportDto {

    private BigDecimal dailyVolume;
    private BigDecimal monthlyVolume;
    private Long totalTrades;
    private BigDecimal totalVolume;
}
