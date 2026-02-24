package org.b2b_trade_order_management.service;

import lombok.RequiredArgsConstructor;
import org.b2b_trade_order_management.dto.order_book.OrderBookDto;
import org.b2b_trade_order_management.dto.order_book.OrderBookItemDto;
import org.b2b_trade_order_management.mapper.OrderBookMapper;
import org.b2b_trade_order_management.repository.BuyOrderRepository;
import org.b2b_trade_order_management.repository.SellOrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderBookService {
    private final BuyOrderRepository buyOrderRepository;
    private final SellOrderRepository sellOrderRepository;

    public OrderBookDto getOrderBook(Long productId) {

        List<OrderBookItemDto> bids =
                buyOrderRepository.findOrderBookBuyOrders(productId)
                        .stream()
                        .map(OrderBookMapper::fromBuyOrder)
                        .toList();

        List<OrderBookItemDto> asks =
                sellOrderRepository.findOrderBookSellOrders(productId)
                        .stream()
                        .map(OrderBookMapper::fromSellOrder)
                        .toList();

        OrderBookDto dto = new OrderBookDto();
        dto.setBids(bids);
        dto.setAsks(asks);

        return dto;
    }
}
