package service;

import java.util.PriorityQueue;

import model.Order;

public class OrderBook {

    private PriorityQueue<Order>
            buyOrders;

    private PriorityQueue<Order>
            sellOrders;

    public OrderBook() {

        buyOrders =
                new PriorityQueue<>(
                        new BuyOrderComparator());

        sellOrders =
                new PriorityQueue<>(
                        new SellOrderComparator());
    }

    public void addOrder(
            Order order) {

        new util.DataManager().saveOrder(order);

        if(order.getType()
                .equalsIgnoreCase("BUY")) {

            buyOrders.add(order);
        }

        else {

            sellOrders.add(order);
        }
    }

    public void loadOrder(Order order) {
        if(order.getType()
                .equalsIgnoreCase("BUY")) {

            buyOrders.add(order);
        }

        else {

            sellOrders.add(order);
        }
    }

    public PriorityQueue<Order>
    getBuyOrders() {

        return buyOrders;
    }

    public PriorityQueue<Order>
    getSellOrders() {

        return sellOrders;
    }
}