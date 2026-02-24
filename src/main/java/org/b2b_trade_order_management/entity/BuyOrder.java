package org.b2b_trade_order_management.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@Table(name = "buy_orders")
public class BuyOrder extends AbstractOrder {

    @ManyToOne(optional = false)
    private User buyer;

}
