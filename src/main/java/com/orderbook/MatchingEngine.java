package com.orderbook;

import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;
import java.util.Map;

@Slf4j
public class MatchingEngine {

    OrderBook orderBook;

    public MatchingEngine(OrderBook orderBook) {
        this.orderBook = orderBook;
    }

    public void buy(Order order) {
        Map.Entry<BigDecimal, Order> entry = orderBook.sellOrders.firstEntry();

        if (entry != null) {
            Order bestSellOrder = entry.getValue();
            if (order.price.compareTo(bestSellOrder.price) >= 0) {
                BigDecimal result = bestSellOrder.qty.subtract(order.qty);
                if (result.compareTo(BigDecimal.ZERO) <= 0) {
                    orderBook.sellOrders.remove(entry.getKey());
                } else {
                    bestSellOrder.setQty(result);
                }

                TradeEvent event = new TradeEvent(order.orderId, bestSellOrder.orderId, bestSellOrder.price, order.qty.intValue());
                log.info("Trade event received: {}", event);
            } else {
                orderBook.buy(order);
            }
        } else {
            orderBook.buy(order);
        }
    }

    public void sell(Order order) {
        Map.Entry<BigDecimal, Order> entry = orderBook.buyOrders.firstEntry();
        if (entry != null) {
            Order bestBuyOrder = orderBook.buyOrders.firstEntry().getValue();
            if (order.price.compareTo(bestBuyOrder.price) <= 0) {

                BigDecimal result = bestBuyOrder.getQty().subtract(order.getQty());
                if (result.compareTo(BigDecimal.ZERO) <= 0) {
                    orderBook.buyOrders.remove(entry.getKey());
                } else {
                    bestBuyOrder.setQty(result);
                }
                TradeEvent event = new TradeEvent(bestBuyOrder.orderId, order.orderId, bestBuyOrder.price, order.qty.intValue());
                log.info("Trade event received: {}", event);
            } else {
                orderBook.sell(order);
            }
        } else {
            orderBook.sell(order);
        }
    }
}
