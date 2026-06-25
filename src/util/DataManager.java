package util;

import model.Trader;
import model.Stock;
import model.Order;
import model.Transaction;
import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DataManager {

    private void ensureDataDirExists() {
        File dataDir = new File("data");
        if (!dataDir.exists()) {
            dataDir.mkdirs();
        }
    }

    public void saveTrader(Trader trader) {
        if (DatabaseManager.isInitialized()) {
            DatabaseManager.saveTrader(trader);
            rewriteTradersCSV();
        } else {
            appendTraderToCSV(trader);
        }
    }

    public void saveStock(Stock stock) {
        if (DatabaseManager.isInitialized()) {
            DatabaseManager.saveStock(stock);
            rewriteStocksCSV();
        } else {
            appendStockToCSV(stock);
        }
    }

    public void deleteStock(int id) {
        if (DatabaseManager.isInitialized()) {
            DatabaseManager.deleteStock(id);
            rewriteStocksCSV();
        } else {
            deleteStockFromCSV(id);
        }
    }

    public void saveHolding(int traderId, String symbol, int quantity) {
        if (DatabaseManager.isInitialized()) {
            DatabaseManager.saveHolding(traderId, symbol, quantity);
            rewriteHoldingsCSV();
        } else {
            appendHoldingToCSV(traderId, symbol, quantity);
        }
    }

    public void deleteHolding(int traderId, String symbol) {
        if (DatabaseManager.isInitialized()) {
            DatabaseManager.deleteHolding(traderId, symbol);
            rewriteHoldingsCSV();
        } else {
            deleteHoldingFromCSV(traderId, symbol);
        }
    }

    public void saveOrder(Order order) {
        if (DatabaseManager.isInitialized()) {
            DatabaseManager.saveOrder(order);
        }
        appendOrderToCSV(order);
    }

    public void saveTransaction(Transaction transaction) {
        if (DatabaseManager.isInitialized()) {
            DatabaseManager.saveTransaction(transaction);
        }
        appendTransactionToCSV(transaction);
    }

    // CSV LOAD FALLBACKS
    public List<Stock> loadStocksFromCSV() {
        List<Stock> stocks = new ArrayList<>();
        File file = new File("data/stocks.csv");
        if (!file.exists()) return stocks;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 4) {
                    int id = Integer.parseInt(parts[0].trim());
                    String symbol = parts[1].trim();
                    String name = parts[2].trim();
                    double price = Double.parseDouble(parts[3].trim());
                    String sector = parts.length > 4 ? parts[4].trim() : "Unknown";
                    long volume = parts.length > 5 ? Long.parseLong(parts[5].trim()) : 0;
                    double marketCap = parts.length > 6 ? Double.parseDouble(parts[6].trim()) : 0;
                    stocks.add(new Stock(id, symbol, name, price, sector, volume, marketCap));
                }
            }
        } catch (Exception e) {
            System.err.println("Error reading stocks.csv fallback: " + e.getMessage());
        }
        return stocks;
    }

    public List<Trader> loadTradersFromCSV() {
        List<Trader> traders = new ArrayList<>();
        File file = new File("data/traders.csv");
        if (!file.exists()) return traders;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 3) {
                    int id = Integer.parseInt(parts[0].trim());
                    String name = parts[1].trim();
                    double balance = Double.parseDouble(parts[2].trim());
                    traders.add(new Trader(id, name, balance));
                }
            }
        } catch (Exception e) {
            System.err.println("Error reading traders.csv fallback: " + e.getMessage());
        }
        return traders;
    }

    public Map<Integer, Map<String, Integer>> loadHoldingsFromCSV() {
        Map<Integer, Map<String, Integer>> holdingsMap = new HashMap<>();
        File file = new File("data/holdings.csv");
        if (!file.exists()) return holdingsMap;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 3) {
                    int traderId = Integer.parseInt(parts[0].trim());
                    String symbol = parts[1].trim();
                    int qty = Integer.parseInt(parts[2].trim());
                    holdingsMap.computeIfAbsent(traderId, k -> new HashMap<>()).put(symbol, qty);
                }
            }
        } catch (Exception e) {
            System.err.println("Error reading holdings.csv fallback: " + e.getMessage());
        }
        return holdingsMap;
    }

    public List<Order> loadOrdersFromCSV() {
        List<Order> orders = new ArrayList<>();
        File file = new File("data/orders.csv");
        if (!file.exists()) return orders;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 6) {
                    int orderId = Integer.parseInt(parts[0].trim());
                    int traderId = Integer.parseInt(parts[1].trim());
                    String symbol = parts[2].trim();
                    int qty = Integer.parseInt(parts[3].trim());
                    double price = Double.parseDouble(parts[4].trim());
                    String type = parts[5].trim();
                    orders.add(new Order(orderId, traderId, symbol, qty, price, type));
                }
            }
        } catch (Exception e) {
            System.err.println("Error reading orders.csv fallback: " + e.getMessage());
        }
        return orders;
    }

    public List<Transaction> loadTransactionsFromCSV() {
        List<Transaction> transactions = new ArrayList<>();
        File file = new File("data/transactions.csv");
        if (!file.exists()) return transactions;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 5) {
                    int buyId = Integer.parseInt(parts[0].trim());
                    int sellId = Integer.parseInt(parts[1].trim());
                    String symbol = parts[2].trim();
                    int qty = Integer.parseInt(parts[3].trim());
                    double price = Double.parseDouble(parts[4].trim());
                    transactions.add(new Transaction(buyId, sellId, symbol, qty, price));
                }
            }
        } catch (Exception e) {
            System.err.println("Error reading transactions.csv fallback: " + e.getMessage());
        }
        return transactions;
    }

    // CSV REWRITE HELPERS
    public void rewriteStocksCSV() {
        if (!DatabaseManager.isInitialized()) return;
        ensureDataDirExists();
        List<Stock> stocks = DatabaseManager.loadStocks();
        try (PrintWriter pw = new PrintWriter(new FileWriter("data/stocks.csv"))) {
            for (Stock s : stocks) {
                pw.println(
                        s.getStockId() + "," +
                        s.getSymbol() + "," +
                        s.getCompanyName() + "," +
                        s.getPrice() + "," +
                        s.getSector() + "," +
                        s.getVolume() + "," +
                        s.getMarketCap()
                );
            }
        } catch (IOException e) {
            System.err.println("Error writing stocks.csv: " + e.getMessage());
        }
    }

    public void rewriteTradersCSV() {
        if (!DatabaseManager.isInitialized()) return;
        ensureDataDirExists();
        List<Trader> traders = DatabaseManager.loadTraders();
        try (PrintWriter pw = new PrintWriter(new FileWriter("data/traders.csv"))) {
            for (Trader t : traders) {
                pw.println(
                        t.getTraderId() + "," +
                        t.getName() + "," +
                        t.getBalance()
                );
            }
        } catch (IOException e) {
            System.err.println("Error writing traders.csv: " + e.getMessage());
        }
    }

    public void rewriteHoldingsCSV() {
        if (!DatabaseManager.isInitialized()) return;
        ensureDataDirExists();
        Map<Integer, Map<String, Integer>> holdingsMap = DatabaseManager.loadHoldings();
        try (PrintWriter pw = new PrintWriter(new FileWriter("data/holdings.csv"))) {
            for (Map.Entry<Integer, Map<String, Integer>> entry : holdingsMap.entrySet()) {
                int traderId = entry.getKey();
                for (Map.Entry<String, Integer> hold : entry.getValue().entrySet()) {
                    pw.println(
                            traderId + "," +
                            hold.getKey() + "," +
                            hold.getValue()
                    );
                }
            }
        } catch (IOException e) {
            System.err.println("Error writing holdings.csv: " + e.getMessage());
        }
    }

    // OFFLINE APPEND AND DELETE METHODS
    private void appendStockToCSV(Stock s) {
        ensureDataDirExists();
        CSVWriter.writeLine(
                "data/stocks.csv",
                s.getStockId() + "," +
                s.getSymbol() + "," +
                s.getCompanyName() + "," +
                s.getPrice() + "," +
                s.getSector() + "," +
                s.getVolume() + "," +
                s.getMarketCap()
        );
    }

    private void deleteStockFromCSV(int id) {
        ensureDataDirExists();
        File file = new File("data/stocks.csv");
        if (!file.exists()) return;
        List<String> remainingLines = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length > 0) {
                    try {
                        int stockId = Integer.parseInt(parts[0].trim());
                        if (stockId == id) continue;
                    } catch (NumberFormatException e) {
                        // ignore
                    }
                }
                remainingLines.add(line);
            }
        } catch (IOException e) {
            System.err.println("Error reading stocks.csv for delete: " + e.getMessage());
        }
        try (PrintWriter pw = new PrintWriter(new FileWriter(file))) {
            for (String line : remainingLines) {
                pw.println(line);
            }
        } catch (IOException e) {
            System.err.println("Error rewriting stocks.csv for delete: " + e.getMessage());
        }
    }

    private void appendTraderToCSV(Trader t) {
        ensureDataDirExists();
        CSVWriter.writeLine(
                "data/traders.csv",
                t.getTraderId() + "," +
                t.getName() + "," +
                t.getBalance()
        );
    }

    private void appendHoldingToCSV(int traderId, String symbol, int quantity) {
        ensureDataDirExists();
        // For holdings, we need to handle updates. So we rewrite the holdings CSV directly.
        // We will read all existing holdings, update/put the new value, and rewrite.
        Map<Integer, Map<String, Integer>> holdingsMap = loadHoldingsFromCSV();
        holdingsMap.computeIfAbsent(traderId, k -> new HashMap<>()).put(symbol, quantity);
        writeAllHoldingsToCSV(holdingsMap);
    }

    private void deleteHoldingFromCSV(int traderId, String symbol) {
        ensureDataDirExists();
        Map<Integer, Map<String, Integer>> holdingsMap = loadHoldingsFromCSV();
        if (holdingsMap.containsKey(traderId)) {
            holdingsMap.get(traderId).remove(symbol);
            if (holdingsMap.get(traderId).isEmpty()) {
                holdingsMap.remove(traderId);
            }
        }
        writeAllHoldingsToCSV(holdingsMap);
    }

    private void writeAllHoldingsToCSV(Map<Integer, Map<String, Integer>> holdingsMap) {
        try (PrintWriter pw = new PrintWriter(new FileWriter("data/holdings.csv"))) {
            for (Map.Entry<Integer, Map<String, Integer>> entry : holdingsMap.entrySet()) {
                int tId = entry.getKey();
                for (Map.Entry<String, Integer> hold : entry.getValue().entrySet()) {
                    pw.println(tId + "," + hold.getKey() + "," + hold.getValue());
                }
            }
        } catch (IOException e) {
            System.err.println("Error writing holdings.csv offline: " + e.getMessage());
        }
    }

    private void appendOrderToCSV(Order o) {
        ensureDataDirExists();
        CSVWriter.writeLine(
                "data/orders.csv",
                o.getOrderId() + "," +
                o.getTraderId() + "," +
                o.getStockSymbol() + "," +
                o.getQuantity() + "," +
                o.getPrice() + "," +
                o.getType()
        );
    }

    private void appendTransactionToCSV(Transaction t) {
        ensureDataDirExists();
        CSVWriter.writeLine(
                "data/transactions.csv",
                t.getBuyOrderId() + "," +
                t.getSellOrderId() + "," +
                t.getStockSymbol() + "," +
                t.getQuantity() + "," +
                t.getPrice()
        );
    }
}