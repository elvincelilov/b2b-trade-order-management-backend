package org.b2b_trade_order_management.mapper;

import org.b2b_trade_order_management.dto.buy_order.BuyOrderResponseDto;
import org.b2b_trade_order_management.entity.BuyOrder;
import org.springframework.stereotype.Component;

@Component
public class BuyOrderMapper {
    public static BuyOrderResponseDto toDto(BuyOrder order) {

        BuyOrderResponseDto dto = new BuyOrderResponseDto();

        dto.setId(order.getId());
        dto.setProductName(order.getProduct().getProductName());
        dto.setPrice(order.getPrice());
        dto.setQuantity(order.getQuantity());
        dto.setRemainingQuantity(order.getRemainingQuantity());
        dto.setStatus(order.getStatus());
        dto.setCreatedAt(order.getCreatedAt());

        return dto;
    }
}
