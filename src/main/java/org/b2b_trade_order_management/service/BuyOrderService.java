package org.b2b_trade_order_management.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.b2b_trade_order_management.dto.buy_order.BuyOrderRequestDto;
import org.b2b_trade_order_management.dto.buy_order.BuyOrderResponseDto;
import org.b2b_trade_order_management.entity.BuyOrder;
import org.b2b_trade_order_management.entity.OrderStatus;
import org.b2b_trade_order_management.entity.Product;
import org.b2b_trade_order_management.entity.User;
import org.b2b_trade_order_management.exception.AlreadyExistsException;
import org.b2b_trade_order_management.exception.NotFoundException;
import org.b2b_trade_order_management.mapper.BuyOrderMapper;
import org.b2b_trade_order_management.repository.BuyOrderRepository;
import org.b2b_trade_order_management.repository.ProductRepository;
import org.b2b_trade_order_management.repository.TradeTransactionRepository;
import org.b2b_trade_order_management.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class BuyOrderService {
    private final BuyOrderRepository buyOrderRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final TradeTransactionRepository tradeRepository;

    public BuyOrderResponseDto create(BuyOrderRequestDto dto, String username) {
        User buyer = userRepository.findByUsername(username)
                .orElseThrow(() -> new NotFoundException("User not found"));

        Product product = productRepository.findById(dto.getProductId())
                .orElseThrow(() -> new NotFoundException("Product not found"));

        if (!product.isActive()) {
            throw new NotFoundException("Product is not active");
        }

        BuyOrder order = new BuyOrder();
        order.setBuyer(buyer);
        order.setProduct(product);
        order.setQuantity(dto.getQuantity());
        order.setPrice(dto.getPrice());
        order.setRemainingQuantity(dto.getQuantity());
        order.setStatus(OrderStatus.CREATED);
        order.setCreatedAt(LocalDateTime.now());

        buyOrderRepository.save(order);

        return BuyOrderMapper.toDto(order);
    }

    public Page<BuyOrderResponseDto> getMyOrders(
            String username,
            OrderStatus status,
            Pageable pageable) {

        User buyer = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Page<BuyOrder> orders;

        if (status != null) {
            orders = buyOrderRepository
                    .findByBuyerIdAndStatus(buyer.getId(), status, pageable);
        } else {
            orders = buyOrderRepository
                    .findByBuyerId(buyer.getId(), pageable);
        }

        return orders.map(BuyOrderMapper::toDto);
    }


    @Transactional
    public void cancel(Long orderId, String username) {

        BuyOrder order = buyOrderRepository.findById(orderId)
                .orElseThrow(() -> new NotFoundException("Order not found"));

        if (!order.getBuyer().getUsername().equals(username)) {
            throw new RuntimeException("Unauthorized");
        }

        if (order.getRemainingQuantity().compareTo(BigDecimal.ZERO) == 0) {
            throw new RuntimeException("Cannot cancel completed order");
        }
        if (order.getStatus() == OrderStatus.CANCELLED) {
            throw new AlreadyExistsException("Order already cancelled");
        }

        order.setStatus(OrderStatus.CANCELLED);
        order.setRemainingQuantity(BigDecimal.ZERO);

        buyOrderRepository.save(order);
    }

}
