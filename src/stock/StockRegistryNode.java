package stock;

import model.Stock;

public class StockRegistryNode {

    Stock stock;
    StockRegistryNode left;
    StockRegistryNode right;
    int height;

    public StockRegistryNode(Stock stock) {
        this.stock = stock;
        this.height = 1;
    }
}
