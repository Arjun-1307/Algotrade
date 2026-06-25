package report;

import java.util.List;
import model.Stock;

public class ReportManager {

    public void generateStockReport(
            List<Stock> stocks) {

        System.out.println(
                "\n===== STOCK REPORT =====");

        for(Stock stock
                : stocks) {

            System.out.println(
                    stock);
        }
    }
}