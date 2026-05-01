package com.orderbook;

import lombok.Value;

import java.math.BigDecimal;


public final class Order {

    public final long orderId;
    public final String symbol;
    public final BigDecimal price;
    public  BigDecimal qty;

    public Order(long orderId, String symbol, BigDecimal price, BigDecimal qty) {
        this.orderId = orderId;
        this.symbol = symbol;
        this.price = price;
        this.qty = qty;
    }

    public void setQty(BigDecimal qty) {
        this.qty = qty;
    }

    public BigDecimal getQty() {
        return qty;
    }

    public String toString() {
        return orderId + " " + symbol + " " + price + " " + qty;
    }


}
