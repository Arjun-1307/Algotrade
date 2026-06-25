package service;

import java.util.Comparator;
import model.Order;

public class SellOrderComparator
        implements Comparator<Order> {

    @Override
    public int compare(
            Order o1,
            Order o2) {

        return Double.compare(
                o1.getPrice(),
                o2.getPrice());
    }
}