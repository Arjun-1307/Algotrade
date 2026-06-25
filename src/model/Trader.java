package model;

public class Trader {

    private int traderId;
    private String name;
    private double balance;
    private Portfolio portfolio;

    public Trader(int traderId,
                  String name,
                  double balance) {

        this.traderId = traderId;
        this.name = name;
        this.balance = balance;
        this.portfolio = new Portfolio(traderId);
    }

    public int getTraderId() {
        return traderId;
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public Portfolio getPortfolio() {
        return portfolio;
    }

    @Override
    public String toString() {

        return "Trader ID : "
                + traderId
                + " Name : "
                + name
                + " Balance : ₹"
                + balance;
    }
}