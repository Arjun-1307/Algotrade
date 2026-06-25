package model;

public class Order {

    private int orderId;
    private int traderId;

    private String stockSymbol;

    private int quantity;

    private double price;

    private String type;

    public Order(
            int orderId,
            int traderId,
            String stockSymbol,
            int quantity,
            double price,
            String type) {

        this.orderId = orderId;
        this.traderId = traderId;
        this.stockSymbol = stockSymbol;
        this.quantity = quantity;
        this.price = price;
        this.type = type;
    }

    public int getOrderId() {
        return orderId;
    }

    public int getTraderId() {
        return traderId;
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

    public String getType() {
        return type;
    }
    
    public String toString() {

        return orderId
                + " "
                + type
                + " "
                + stockSymbol
                + " Qty:"
                + quantity
                + " Price:"
                + price;
    }
}