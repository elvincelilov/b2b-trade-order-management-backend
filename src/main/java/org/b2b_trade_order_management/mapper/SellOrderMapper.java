package org.b2b_trade_order_management.mapper;

import org.b2b_trade_order_management.dto.sell_order.SellOrderResponseDto;
import org.b2b_trade_order_management.entity.SellOrder;
import org.springframework.stereotype.Component;

@Component
public class SellOrderMapper {

    public static SellOrderResponseDto toDto(SellOrder order) {

        SellOrderResponseDto dto = new SellOrderResponseDto();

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
