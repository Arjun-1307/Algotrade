package stock;

import java.util.ArrayList;
import java.util.List;
import model.Stock;
import util.DataManager;

public class StockManager {

    private StockRegistry registry = new StockRegistry();

    private List<Stock> stockList =
            new ArrayList<>();

    public void addStock(Stock stock) {

        registry.registerStock(stock);

        stockList.add(stock);

        DataManager dataManager =
                new DataManager();

        dataManager.saveStock(stock);
    }

    public void loadStock(Stock stock) {
        registry.registerStock(stock);
        stockList.add(stock);
    }

    public void searchStock(int id) {

        Stock stock =
                registry.findStock(id);

        if(stock != null)
            System.out.println(stock);
        else
            System.out.println(
                    "Stock Not Found");
    }
    
    public void deleteStock(int id) {

        registry.unregisterStock(id);

        stockList.removeIf(
                stock ->
                stock.getStockId() == id);

        DataManager dataManager =
                new DataManager();

        dataManager.deleteStock(id);
    }

    public void displayStocks() {

        registry.displayStocks();
    }

    public List<Stock> getStockList() {

        return stockList;
    }
}