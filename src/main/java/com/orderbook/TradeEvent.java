package com.orderbook;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class TradeEvent {
    private long buyOrderId;
    private long sellOrderId;
    private BigDecimal price;
    private int qty;
}
