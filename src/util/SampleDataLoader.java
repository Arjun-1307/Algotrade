package util;

import model.Stock;
import stock.StockManager;

public class SampleDataLoader {

    public static void loadStocks(
            StockManager manager) {

        manager.addStock(
            new Stock(
                101,
                "TCS",
                "TataConsultancy",
                4100,
                "IT",
                100000,
                1500000));

        manager.addStock(
            new Stock(
                102,
                "INFY",
                "Infosys",
                1800,
                "IT",
                200000,
                900000));

        manager.addStock(
            new Stock(
                103,
                "HDFCBANK",
                "HDFC",
                1650,
                "Banking",
                300000,
                1200000));
    }
}