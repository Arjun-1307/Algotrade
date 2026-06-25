package service;

import java.util.List;
import model.Stock;

public class PerformanceAnalyzer {

    public void analyze(
            List<Stock> stocks) {

        if(stocks.isEmpty()) {

            System.out.println(
                    "No Stocks Available");

            return;
        }

        Stock highest =
                stocks.get(0);

        Stock lowest =
                stocks.get(0);

        double totalPrice = 0;

        for(Stock stock : stocks) {

            totalPrice +=
                    stock.getPrice();

            if(stock.getPrice()
                    >
                    highest.getPrice()) {

                highest = stock;
            }

            if(stock.getPrice()
                    <
                    lowest.getPrice()) {

                lowest = stock;
            }
        }

        double average =
                totalPrice /
                stocks.size();

        System.out.println(
                "\n===== PERFORMANCE ANALYSIS =====");

        System.out.println(
                "Average Price : "
                + average);

        System.out.println(
                "Highest Stock : "
                + highest);

        System.out.println(
                "Lowest Stock : "
                + lowest);
    }
}