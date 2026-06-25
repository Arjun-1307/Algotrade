package service;

import model.Order;

import java.util.ArrayList;
import java.util.List;

public class OrderManager {

    private List<Order> orders;

    public OrderManager() {

        orders =
                new ArrayList<>();
    }

    public void placeOrder(
            Order order) {

        orders.add(order);

        System.out.println(
                "Order Placed");
    }

    public void displayOrders() {

        for(Order order
                :
                orders) {

            System.out.println(
                    order.getOrderId()
                    + " "
                    + order.getType()
                    + " "
                    + order.getStockSymbol());
        }
    }
}