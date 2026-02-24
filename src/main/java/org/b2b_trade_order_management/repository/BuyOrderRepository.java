package org.b2b_trade_order_management.repository;

import org.b2b_trade_order_management.entity.BuyOrder;
import org.b2b_trade_order_management.entity.OrderStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BuyOrderRepository extends JpaRepository<BuyOrder, Long> {
    Page<BuyOrder> findByBuyerId(Long buyerId, Pageable pageable);

    Page<BuyOrder> findByBuyerIdAndStatus(
            Long buyerId,
            OrderStatus status,
            Pageable pageable
    );

    @Query("""
    SELECT b
    FROM BuyOrder b
    WHERE b.product.id = :productId
    AND b.remainingQuantity > 0
    ORDER BY b.price DESC, b.createdAt ASC
""")
    List<BuyOrder> findOrderBookBuyOrders(Long productId);
}
