package model;

public class Transaction {

    private int buyOrderId;
    private int sellOrderId;
    private String stockSymbol;
    private int quantity;
    private double price;

    public Transaction(
            int buyOrderId,
            int sellOrderId,
            String stockSymbol,
            int quantity,
            double price) {

        this.buyOrderId = buyOrderId;
        this.sellOrderId = sellOrderId;
        this.stockSymbol = stockSymbol;
        this.quantity = quantity;
        this.price = price;
    }

    public int getBuyOrderId() {
        return buyOrderId;
    }

    public int getSellOrderId() {
        return sellOrderId;
    }

    public String getStockSymbol() {
        return stockSymbol;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {

        return "BUY:" + buyOrderId
                + " SELL:" + sellOrderId
                + " STOCK:" + stockSymbol
                + " QTY:" + quantity
                + " PRICE:" + price;
    }
}