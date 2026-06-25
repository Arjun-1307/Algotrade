package model;

public class HistoricalPrice {

    private String date;
    private double price;

    public HistoricalPrice(String date, double price) {
        this.date = date;
        this.price = price;
    }

    public String getDate() {
        return date;
    }

    public double getPrice() {
        return price;
    }
}