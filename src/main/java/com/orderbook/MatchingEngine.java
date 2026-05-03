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

    public void buy(Order buyOrder) {
        Map.Entry<BigDecimal, Order> entry = orderBook.sellOrders.firstEntry();

        if (entry != null) {
            Order bestSellOrder = entry.getValue();
            if (buyOrder.price.compareTo(bestSellOrder.price) >= 0) {
                BigDecimal result = bestSellOrder.qty.subtract(buyOrder.qty);
                if (result.compareTo(BigDecimal.ZERO) <= 0) {
                    orderBook.sellOrders.remove(entry.getKey());
                } else {
                    bestSellOrder.setQty(result);
                }

                TradeEvent event = new TradeEvent(buyOrder.orderId, bestSellOrder.orderId, bestSellOrder.price, buyOrder.qty.intValue());
                log.info("Trade event received: {}", event);
            } else {
                orderBook.buy(buyOrder);
            }
        } else {
            orderBook.buy(buyOrder);
        }
    }

    public void sell(Order sellOrder) {
        Map.Entry<BigDecimal, Order> entry = orderBook.buyOrders.firstEntry();
        if (entry != null) {
            Order bestBuyOrder = orderBook.buyOrders.firstEntry().getValue();
            if (sellOrder.price.compareTo(bestBuyOrder.price) <= 0) {

                int compare = sellOrder.qty.compareTo(bestBuyOrder.qty);
                if (compare > 0) { //sell Order more qty
                    orderBook.buyOrders.remove(entry.getKey());
                    throwTradeEvent(new TradeEvent(bestBuyOrder.orderId, sellOrder.orderId, bestBuyOrder.price, bestBuyOrder.qty.intValue()));
                    BigDecimal result = sellOrder.getQty().subtract(bestBuyOrder.getQty());
                    sellOrder.setQty(result);
                    sell(sellOrder);
                } else if (compare == 0) {
                    orderBook.buyOrders.remove(entry.getKey());
                    throwTradeEvent(new TradeEvent(bestBuyOrder.orderId, sellOrder.orderId, bestBuyOrder.price, sellOrder.qty.intValue()));
                } else {//buy order have more qty
                    BigDecimal result = bestBuyOrder.getQty().subtract(sellOrder.getQty());
                    bestBuyOrder.setQty(result);
                    throwTradeEvent(new TradeEvent(bestBuyOrder.orderId, sellOrder.orderId, bestBuyOrder.price, sellOrder.qty.intValue()));
                }
            } else {
                orderBook.sell(sellOrder);
            }
        } else {
            orderBook.sell(sellOrder);
        }
    }

    private void throwTradeEvent(TradeEvent event) {
        log.info("Trade event received: {}", event);
    }
}
