package service;

import model.Order;
import model.Transaction;

public class MatchingEngine {

    private OrderBook orderBook;
    private TransactionManager transactionManager;

    public MatchingEngine(
            OrderBook orderBook,
            TransactionManager transactionManager) {

        this.orderBook = orderBook;
        this.transactionManager =
                transactionManager;
    }

    public void matchOrders() {

        while(
                !orderBook
                        .getBuyOrders()
                        .isEmpty()

                        &&

                        !orderBook
                                .getSellOrders()
                                .isEmpty()) {

            Order buyOrder =
                    orderBook
                            .getBuyOrders()
                            .peek();

            Order sellOrder =
                    orderBook
                            .getSellOrders()
                            .peek();

            if(buyOrder.getPrice()

                    >=

                    sellOrder.getPrice()) {

                System.out.println(
                        "\nTRADE EXECUTED");

                System.out.println(
                        buyOrder);

                System.out.println(
                        sellOrder);

                orderBook
                        .getBuyOrders()
                        .poll();

                orderBook
                        .getSellOrders()
                        .poll();
                Transaction transaction =
                        new Transaction(
                                buyOrder.getOrderId(),
                                sellOrder.getOrderId(),
                                buyOrder.getStockSymbol(),
                                Math.min(
                                        buyOrder.getQuantity(),
                                        sellOrder.getQuantity()),
                                sellOrder.getPrice());

                transactionManager
                        .addTransaction(
                                transaction);
            }

            else {

                break;
            }
        }
    }
}