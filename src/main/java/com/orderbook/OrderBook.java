package com.orderbook;

import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.TreeMap;

@Slf4j
public class OrderBook {

    TreeMap<BigDecimal, Order> buyOrders = new TreeMap<>(Comparator.reverseOrder());
    TreeMap<BigDecimal, Order> sellOrders = new TreeMap<>();


    public void buy(Order order) {
        buyOrders.put(order.price, order);
    }

    public void sell(Order btc) {
        sellOrders.put(btc.price, btc);
    }


    public void dump() {

        log.info("-----------BUY ORDERS---------------");
        buyOrders.forEach((price, order) -> {
            log.info("price: {}, qty: {}", price, order.qty);
        });
        log.info("-----------SELL ORDERS---------------");
        sellOrders.forEach((price, order) -> {
            log.info("price: {}, qty: {}", price, order.qty);
        });

    }
}
