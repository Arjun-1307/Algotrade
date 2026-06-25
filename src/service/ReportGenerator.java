package service;

import java.util.List;
import model.Stock;

public class ReportGenerator {

    public void generateReport(
            List<Stock> stocks,
            int traderCount,
            int buyOrders,
            int sellOrders,
            int transactionCount) {

        System.out.println(
                "\n===== ALGOTRADE REPORT =====");

        System.out.println(
                "Total Stocks      : "
                + stocks.size());

        System.out.println(
                "Total Traders     : "
                + traderCount);

        System.out.println(
                "Buy Orders        : "
                + buyOrders);

        System.out.println(
                "Sell Orders       : "
                + sellOrders);

        System.out.println(
                "Transactions      : "
                + transactionCount);

        System.out.println(
                "\n===== REPORT GENERATED =====");
    }
}