package org.b2b_trade_order_management.repository;

import org.b2b_trade_order_management.entity.OrderStatus;
import org.b2b_trade_order_management.entity.SellOrder;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SellOrderRepository extends JpaRepository<SellOrder, Long> {
    Page<SellOrder> findBySellerId(Long sellerId, Pageable pageable);

    Page<SellOrder> findBySellerIdAndStatus(
            Long buyerId,
            OrderStatus status,
            Pageable pageable
    );

    @Query("""
    SELECT s
    FROM SellOrder s
    WHERE s.product.id = :productId
    AND s.remainingQuantity > 0
    ORDER BY s.price ASC, s.createdAt ASC
""")
    List<SellOrder> findOrderBookSellOrders(Long productId);
}
