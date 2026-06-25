package service;

import java.util.Comparator;
import model.Order;

public class BuyOrderComparator
        implements Comparator<Order> {

    @Override
    public int compare(
            Order o1,
            Order o2) {

        return Double.compare(
                o2.getPrice(),
                o1.getPrice());
    }
}