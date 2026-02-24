package org.b2b_trade_order_management.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.b2b_trade_order_management.dto.trade_transaction.MatchRequestDto;
import org.b2b_trade_order_management.dto.trade_transaction.TradeTransactionResponseDto;
import org.b2b_trade_order_management.entity.*;
import org.b2b_trade_order_management.exception.AlreadyExistsException;
import org.b2b_trade_order_management.exception.NotFoundException;
import org.b2b_trade_order_management.mapper.TradeTransactionMapper;
import org.b2b_trade_order_management.repository.BuyOrderRepository;
import org.b2b_trade_order_management.repository.SellOrderRepository;
import org.b2b_trade_order_management.repository.TradeTransactionRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class TradeTransactionService {
    private final TradeTransactionRepository tradeRepository;
    private final BuyOrderRepository buyOrderRepository;
    private final SellOrderRepository sellOrderRepository;


    @Transactional
    public TradeTransactionResponseDto matchOrders(MatchRequestDto dto) {

        BuyOrder buyOrder = buyOrderRepository.findById(dto.getBuyOrderId())
                .orElseThrow(() -> new NotFoundException("Buy order not found"));

        SellOrder sellOrder = sellOrderRepository.findById(dto.getSellOrderId())
                .orElseThrow(() -> new NotFoundException("Sell order not found"));

        if (!buyOrder.getProduct().getId()
                .equals(sellOrder.getProduct().getId())) {
            throw new NotFoundException("Products do not match");
        }

        if (buyOrder.getStatus() == OrderStatus.COMPLETED ||
                sellOrder.getStatus() == OrderStatus.COMPLETED) {
            throw new AlreadyExistsException("Order already completed");
        }

        BigDecimal tradedQuantity =
                buyOrder.getRemainingQuantity()
                        .min(sellOrder.getRemainingQuantity());

        if (tradedQuantity.compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("Nothing to match");
        }

        BigDecimal tradePrice = sellOrder.getPrice();
        BigDecimal totalAmount = tradePrice.multiply(tradedQuantity);



        TradeTransaction transaction = new TradeTransaction();
        transaction.setBuyOrder(buyOrder);
        transaction.setSellOrder(sellOrder);
        transaction.setTradedQuantity(tradedQuantity);
        transaction.setTradePrice(tradePrice);
        transaction.setTotalAmount(totalAmount);
        transaction.setTradeDate(LocalDateTime.now());

        tradeRepository.save(transaction);

        buyOrder.setRemainingQuantity(
                buyOrder.getRemainingQuantity().subtract(tradedQuantity)
        );

        sellOrder.setRemainingQuantity(
                sellOrder.getRemainingQuantity().subtract(tradedQuantity)
        );

        updateStatus(buyOrder);
        updateStatus(sellOrder);

        return TradeTransactionMapper.toDto(transaction);
    }


    private void updateStatus(AbstractOrder order) {

        if (order.getRemainingQuantity().compareTo(BigDecimal.ZERO) == 0) {
            order.setStatus(OrderStatus.COMPLETED);
        } else {
            order.setStatus(OrderStatus.PARTIALLY_MATCHED);
        }
    }
}
