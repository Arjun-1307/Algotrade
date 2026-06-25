package model;

public class Stock {

    private int stockId;
    private String symbol;
    private String companyName;
    private double price;
    private String sector;
    private long volume;
    private double marketCap;

    public Stock(int stockId,
            String symbol,
            String companyName,
            double price,
            String sector,
            long volume,
            double marketCap) {

        this.stockId = stockId;
        this.symbol = symbol;
        this.companyName = companyName;
        this.price = price;
        this.sector = sector;
        this.volume = volume;
        this.marketCap = marketCap;
    }
    
    

    public int getStockId() {
        return stockId;
    }

    public String getSymbol() {
        return symbol;
    }

    public String getCompanyName() {
        return companyName;
    }

    public double getPrice() {
        return price;
    }

    public String getSector() {
        return sector;
    }
    
    public long getVolume() {
        return volume;
    }

    public double getMarketCap() {
        return marketCap;
    }

    @Override
    public String toString() {
        return "ID: " + stockId +
               " | Symbol: " + symbol +
               " | Company: " + companyName +
               " | Price: ₹" + price +
               " | Sector: " + sector +
               " | Volume: " + volume +
               " | Market Cap: ₹" + marketCap;
    }
}