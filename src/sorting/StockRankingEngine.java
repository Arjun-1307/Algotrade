package sorting;

import java.util.List;

import model.Stock;

public class StockRankingEngine {

    public void displayRanking(
            List<Stock> stocks) {

        System.out.println(
                "\n===== STOCK RANKING =====");

        int rank = 1;

        for(Stock stock : stocks) {

            System.out.println(
                    rank++
                    + ". "
                    + stock.getSymbol()
                    + " Price: "
                    + stock.getPrice());
        }
    }
}