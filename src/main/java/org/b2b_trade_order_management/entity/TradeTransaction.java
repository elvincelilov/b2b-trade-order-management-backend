package org.b2b_trade_order_management.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name="trade_transactions")
@NoArgsConstructor
public class TradeTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    private BuyOrder buyOrder;

    @ManyToOne(optional = false)
    private SellOrder sellOrder;

    @Column(nullable = false)
    private BigDecimal tradedQuantity;

    @Column(nullable = false)
    private BigDecimal tradePrice;

    @Column(nullable = false)
    private BigDecimal totalAmount;

    private LocalDateTime tradeDate;
}
