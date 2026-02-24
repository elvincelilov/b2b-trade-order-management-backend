package org.b2b_trade_order_management.mapper;

import org.b2b_trade_order_management.dto.trade_transaction.TradeTransactionResponseDto;
import org.b2b_trade_order_management.entity.TradeTransaction;
import org.springframework.stereotype.Component;

@Component
public class TradeTransactionMapper {
    public static TradeTransactionResponseDto toDto(TradeTransaction trade) {

        TradeTransactionResponseDto dto =
                new TradeTransactionResponseDto();

        dto.setId(trade.getId());
        dto.setBuyOrderId(trade.getBuyOrder().getId());
        dto.setSellOrderId(trade.getSellOrder().getId());
        dto.setProductName(
                trade.getBuyOrder().getProduct().getProductName()
        );
        dto.setTradedQuantity(trade.getTradedQuantity());
        dto.setTradePrice(trade.getTradePrice());
        dto.setTotalAmount(trade.getTotalAmount());
        dto.setTradeDate(trade.getTradeDate());

        return dto;
    }
}
