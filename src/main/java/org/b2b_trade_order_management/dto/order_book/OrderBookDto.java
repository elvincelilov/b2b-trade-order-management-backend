package org.b2b_trade_order_management.dto.order_book;

import lombok.Data;

import java.util.List;

@Data
public class OrderBookDto {
    private List<OrderBookItemDto> bids;
    private List<OrderBookItemDto> asks;
}
