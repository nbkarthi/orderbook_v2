package com.orderbook;

import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;

@Slf4j
public class App {


    public static void main(String args[]){
        System.out.println("Hello World!");

        OrderBook orderBook = new OrderBook();
        MatchingEngine matchingEngine = new MatchingEngine(orderBook);

        matchingEngine.buy(new Order(1,"BTC",new BigDecimal(75001),new BigDecimal(2)));
        matchingEngine.buy(new Order(1,"BTC",new BigDecimal(75003),new BigDecimal(2)));
        matchingEngine.buy(new Order(1,"BTC",new BigDecimal(75002),new BigDecimal(2)));


        matchingEngine.sell(new Order(1,"BTC",new BigDecimal(75006),new BigDecimal(1)));
        matchingEngine.sell(new Order(1,"BTC",new BigDecimal(75004),new BigDecimal(1)));
        matchingEngine.sell(new Order(1,"BTC",new BigDecimal(75005),new BigDecimal(1)));

        matchingEngine.sell(new Order(1,"BTC",new BigDecimal(75001),new BigDecimal(1)));
        matchingEngine.buy(new Order(1,"BTC",new BigDecimal(75006),new BigDecimal(1)));

        matchingEngine.sell(new Order(1,"BTC",new BigDecimal(75001),new BigDecimal(5)));
        orderBook.dump();

    }
}
