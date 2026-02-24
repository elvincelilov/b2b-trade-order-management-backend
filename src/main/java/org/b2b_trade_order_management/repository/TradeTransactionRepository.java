package org.b2b_trade_order_management.repository;

import org.b2b_trade_order_management.entity.TradeTransaction;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Repository
public interface TradeTransactionRepository extends JpaRepository<TradeTransaction, Long> {



    @Query("""
        SELECT SUM(t.totalAmount)
        FROM TradeTransaction t
        WHERE t.tradeDate BETWEEN :start AND :end
    """)
    BigDecimal getVolumeBetween(LocalDateTime start, LocalDateTime end);

    @Query("SELECT COUNT(t) FROM TradeTransaction t")
    Long getTotalTradeCount();

    @Query("SELECT SUM(t.totalAmount) FROM TradeTransaction t")
    BigDecimal getTotalVolume();


    @Query("""
        SELECT SUM(t.totalAmount)
        FROM TradeTransaction t
        WHERE 
        (t.buyOrder.buyer.id = :userId OR 
         t.sellOrder.seller.id = :userId)
    """)
    BigDecimal getUserTotalVolume(Long userId);


    @Query("""
        SELECT COUNT(t)
        FROM TradeTransaction t
        WHERE 
        (t.buyOrder.buyer.id = :userId OR 
         t.sellOrder.seller.id = :userId)
    """)
    Long getUserTradeCount(Long userId);


    @Query("""
        SELECT SUM(t.totalAmount)
        FROM TradeTransaction t
        WHERE 
        (t.buyOrder.buyer.id = :userId OR 
         t.sellOrder.seller.id = :userId)
        AND t.tradeDate BETWEEN :start AND :end
    """)
    BigDecimal getUserVolumeBetween(Long userId,
                                    LocalDateTime start,
                                    LocalDateTime end);


    @Query("""
        SELECT t
        FROM TradeTransaction t
        WHERE 
        (t.buyOrder.buyer.id = :userId OR 
         t.sellOrder.seller.id = :userId)
    """)
    Page<TradeTransaction> findUserHistory(Long userId, Pageable pageable);



    Page<TradeTransaction> findAll(Pageable pageable);

}
