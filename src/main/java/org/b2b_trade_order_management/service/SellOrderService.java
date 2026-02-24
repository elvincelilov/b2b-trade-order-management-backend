package org.b2b_trade_order_management.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.b2b_trade_order_management.dto.sell_order.SellOrderRequestDto;
import org.b2b_trade_order_management.dto.sell_order.SellOrderResponseDto;
import org.b2b_trade_order_management.entity.OrderStatus;
import org.b2b_trade_order_management.entity.Product;
import org.b2b_trade_order_management.entity.SellOrder;
import org.b2b_trade_order_management.entity.User;
import org.b2b_trade_order_management.exception.NotFoundException;
import org.b2b_trade_order_management.mapper.SellOrderMapper;
import org.b2b_trade_order_management.repository.ProductRepository;
import org.b2b_trade_order_management.repository.SellOrderRepository;
import org.b2b_trade_order_management.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class SellOrderService {
    private final SellOrderRepository sellOrderRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public SellOrderResponseDto create(SellOrderRequestDto dto, String username) {
        User seller = userRepository.findByUsername(username)
                .orElseThrow(() -> new NotFoundException("User not found"));

        Product product = productRepository.findById(dto.getProductId())
                .orElseThrow(() -> new NotFoundException("Product not found"));

        if(!product.isActive()){
            throw new NotFoundException("Product is not active");
        }

        SellOrder sellOrder = new SellOrder();
        sellOrder.setProduct(product);
        sellOrder.setSeller(seller);
        sellOrder.setQuantity(dto.getQuantity());
        sellOrder.setPrice(dto.getPrice());
        sellOrder.setRemainingQuantity(dto.getQuantity());
        sellOrder.setStatus(OrderStatus.CREATED);
        sellOrder.setCreatedAt(LocalDateTime.now());

        sellOrderRepository.save(sellOrder);

        return SellOrderMapper.toDto(sellOrder);

    }

    public Page<SellOrderResponseDto> getMyOrders(String username,
                                                  OrderStatus status ,
                                                  Pageable pageable) {

        User seller = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Page<SellOrder> orders;

        if (status != null) {
            orders = sellOrderRepository
                    .findBySellerIdAndStatus(seller.getId(), status, pageable);
        } else {
            orders = sellOrderRepository
                    .findBySellerId(seller.getId(), pageable);
        }

        return orders.map(SellOrderMapper::toDto);
    }

    @Transactional
    public void cancel(Long orderId, String username) {

        SellOrder order = sellOrderRepository.findById(orderId)
                .orElseThrow(() -> new NotFoundException("Order not found"));

        if (!order.getSeller().getUsername().equals(username)) {
            throw new RuntimeException("Unauthorized action");
        }

        if (order.getRemainingQuantity().compareTo(BigDecimal.ZERO) == 0) {
            throw new RuntimeException("Cannot cancel completed order");
        }

        if (order.getStatus() == OrderStatus.CANCELLED) {
            throw new RuntimeException("Order already cancelled");
        }

        order.setStatus(OrderStatus.CANCELLED);
        order.setRemainingQuantity(BigDecimal.ZERO);

        sellOrderRepository.save(order);
    }
}
