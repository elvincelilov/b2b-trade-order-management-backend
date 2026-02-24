package org.b2b_trade_order_management.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="sell_orders")
@Data
@NoArgsConstructor
public class SellOrder extends AbstractOrder {
    @ManyToOne(optional = false)
    private User seller;
}
