package org.b2b_trade_order_management.mapper;

import org.b2b_trade_order_management.dto.order_book.OrderBookItemDto;
import org.b2b_trade_order_management.entity.BuyOrder;
import org.b2b_trade_order_management.entity.SellOrder;
import org.springframework.stereotype.Component;

@Component
public class OrderBookMapper {

    public static OrderBookItemDto fromBuyOrder(BuyOrder order) {
        OrderBookItemDto dto = new OrderBookItemDto();
        dto.setPrice(order.getPrice());
        dto.setQuantity(order.getQuantity());
        return dto;
    }

    public static OrderBookItemDto fromSellOrder(SellOrder order) {
        OrderBookItemDto dto = new OrderBookItemDto();
        dto.setPrice(order.getPrice());
        dto.setQuantity(order.getQuantity());
        return dto;
    }
}
