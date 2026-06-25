package util;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import model.Stock;
import model.Trader;
import model.Order;
import model.Transaction;

public class DatabaseManager {

    private static Properties props = new Properties();
    private static boolean initialized = false;

    public static boolean isInitialized() {
        return initialized;
    }

    static {
        try (FileInputStream fis = new FileInputStream("db.properties")) {
            props.load(fis);
            // Load driver class to register it
            Class.forName("org.postgresql.Driver");
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Failed to load db.properties or PostgreSQL JDBC Driver: " + e.getMessage());
        }
    }

    public static Connection getConnection() throws SQLException {
        String host = props.getProperty("db.host", "localhost");
        String port = props.getProperty("db.port", "5000");
        String dbName = props.getProperty("db.name", "algotrade");
        String user = props.getProperty("db.username", "postgres");
        String pass = props.getProperty("db.password", "postgres");

        String url = "jdbc:postgresql://" + host + ":" + port + "/" + dbName;
        return DriverManager.getConnection(url, user, pass);
    }

    private static Connection getServerConnection() throws SQLException {
        String host = props.getProperty("db.host", "localhost");
        String port = props.getProperty("db.port", "5000");
        String user = props.getProperty("db.username", "postgres");
        String pass = props.getProperty("db.password", "postgres");

        // Connect to system database "postgres" to manage/create database
        String url = "jdbc:postgresql://" + host + ":" + port + "/postgres";
        return DriverManager.getConnection(url, user, pass);
    }

    public static synchronized void initializeDatabase() {
        if (initialized) return;

        try {
            // Step 1: Ensure database exists
            createDatabaseIfNotExists();

            // Step 2: Initialize Tables
            try (Connection conn = getConnection();
                 Statement stmt = conn.createStatement()) {

                // Stocks Table
                stmt.execute("CREATE TABLE IF NOT EXISTS stocks (" +
                        "stock_id INT PRIMARY KEY, " +
                        "symbol VARCHAR(50) NOT NULL, " +
                        "company_name VARCHAR(100) NOT NULL, " +
                        "price DOUBLE PRECISION NOT NULL, " +
                        "sector VARCHAR(50), " +
                        "volume BIGINT, " +
                        "market_cap DOUBLE PRECISION" +
                        ")");

                // Traders Table
                stmt.execute("CREATE TABLE IF NOT EXISTS traders (" +
                        "trader_id INT PRIMARY KEY, " +
                        "name VARCHAR(100) NOT NULL, " +
                        "balance DOUBLE PRECISION NOT NULL" +
                        ")");

                // Portfolio Holdings Table
                stmt.execute("CREATE TABLE IF NOT EXISTS holdings (" +
                        "trader_id INT REFERENCES traders(trader_id) ON DELETE CASCADE, " +
                        "stock_symbol VARCHAR(50) NOT NULL, " +
                        "quantity INT NOT NULL, " +
                        "PRIMARY KEY (trader_id, stock_symbol)" +
                        ")");

                // Orders Table
                stmt.execute("CREATE TABLE IF NOT EXISTS orders (" +
                        "order_id INT PRIMARY KEY, " +
                        "trader_id INT, " +
                        "stock_symbol VARCHAR(50) NOT NULL, " +
                        "quantity INT NOT NULL, " +
                        "price DOUBLE PRECISION NOT NULL, " +
                        "type VARCHAR(10) NOT NULL" +
                        ")");

                // Transactions Table
                stmt.execute("CREATE TABLE IF NOT EXISTS transactions (" +
                        "transaction_id SERIAL PRIMARY KEY, " +
                        "buy_order_id INT NOT NULL, " +
                        "sell_order_id INT NOT NULL, " +
                        "stock_symbol VARCHAR(50) NOT NULL, " +
                        "quantity INT NOT NULL, " +
                        "price DOUBLE PRECISION NOT NULL, " +
                        "timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP" +
                        ")");

                System.out.println("PostgreSQL database tables initialized successfully.");
                initialized = true;
            }
        } catch (SQLException e) {
            System.err.println("Database initialization failed: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void createDatabaseIfNotExists() {
        String dbName = props.getProperty("db.name", "algotrade");

        try (Connection conn = getServerConnection();
             Statement stmt = conn.createStatement()) {

            ResultSet rs = stmt.executeQuery("SELECT 1 FROM pg_database WHERE datname = '" + dbName + "'");
            if (!rs.next()) {
                System.out.println("Database '" + dbName + "' does not exist. Creating database...");
                stmt.executeUpdate("CREATE DATABASE " + dbName);
                System.out.println("Database '" + dbName + "' created successfully.");
            }
        } catch (SQLException e) {
            System.err.println("Error checking/creating database: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // CRUD FOR STOCKS
    public static void saveStock(Stock stock) {
        String sql = "INSERT INTO stocks (stock_id, symbol, company_name, price, sector, volume, market_cap) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?) " +
                     "ON CONFLICT (stock_id) DO UPDATE SET " +
                     "symbol = EXCLUDED.symbol, " +
                     "company_name = EXCLUDED.company_name, " +
                     "price = EXCLUDED.price, " +
                     "sector = EXCLUDED.sector, " +
                     "volume = EXCLUDED.volume, " +
                     "market_cap = EXCLUDED.market_cap";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, stock.getStockId());
            pstmt.setString(2, stock.getSymbol());
            pstmt.setString(3, stock.getCompanyName());
            pstmt.setDouble(4, stock.getPrice());
            pstmt.setString(5, stock.getSector());
            pstmt.setLong(6, stock.getVolume());
            pstmt.setDouble(7, stock.getMarketCap());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error saving stock to DB: " + e.getMessage());
        }
    }

    public static void deleteStock(int stockId) {
        String sql = "DELETE FROM stocks WHERE stock_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, stockId);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error deleting stock from DB: " + e.getMessage());
        }
    }

    public static List<Stock> loadStocks() {
        List<Stock> stocks = new ArrayList<>();
        String sql = "SELECT * FROM stocks ORDER BY stock_id";
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                stocks.add(new Stock(
                        rs.getInt("stock_id"),
                        rs.getString("symbol"),
                        rs.getString("company_name"),
                        rs.getDouble("price"),
                        rs.getString("sector"),
                        rs.getLong("volume"),
                        rs.getDouble("market_cap")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error loading stocks from DB: " + e.getMessage());
        }
        return stocks;
    }

    // CRUD FOR TRADERS
    public static void saveTrader(Trader trader) {
        String sql = "INSERT INTO traders (trader_id, name, balance) VALUES (?, ?, ?) " +
                     "ON CONFLICT (trader_id) DO UPDATE SET " +
                     "name = EXCLUDED.name, " +
                     "balance = EXCLUDED.balance";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, trader.getTraderId());
            pstmt.setString(2, trader.getName());
            pstmt.setDouble(3, trader.getBalance());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error saving trader to DB: " + e.getMessage());
        }
    }

    public static List<Trader> loadTraders() {
        List<Trader> traders = new ArrayList<>();
        String sql = "SELECT * FROM traders ORDER BY trader_id";
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                traders.add(new Trader(
                        rs.getInt("trader_id"),
                        rs.getString("name"),
                        rs.getDouble("balance")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error loading traders from DB: " + e.getMessage());
        }
        return traders;
    }

    // CRUD FOR HOLDINGS
    public static void saveHolding(int traderId, String symbol, int quantity) {
        String sql = "INSERT INTO holdings (trader_id, stock_symbol, quantity) VALUES (?, ?, ?) " +
                     "ON CONFLICT (trader_id, stock_symbol) DO UPDATE SET " +
                     "quantity = EXCLUDED.quantity";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, traderId);
            pstmt.setString(2, symbol);
            pstmt.setInt(3, quantity);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error saving holding to DB: " + e.getMessage());
        }
    }

    public static void deleteHolding(int traderId, String symbol) {
        String sql = "DELETE FROM holdings WHERE trader_id = ? AND stock_symbol = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, traderId);
            pstmt.setString(2, symbol);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error deleting holding from DB: " + e.getMessage());
        }
    }

    public static Map<Integer, Map<String, Integer>> loadHoldings() {
        Map<Integer, Map<String, Integer>> holdingsMap = new HashMap<>();
        String sql = "SELECT * FROM holdings";
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                int traderId = rs.getInt("trader_id");
                String symbol = rs.getString("stock_symbol");
                int quantity = rs.getInt("quantity");

                holdingsMap.computeIfAbsent(traderId, k -> new HashMap<>()).put(symbol, quantity);
            }
        } catch (SQLException e) {
            System.err.println("Error loading holdings from DB: " + e.getMessage());
        }
        return holdingsMap;
    }

    // CRUD FOR ORDERS
    public static void saveOrder(Order order) {
        String sql = "INSERT INTO orders (order_id, trader_id, stock_symbol, quantity, price, type) VALUES (?, ?, ?, ?, ?, ?) " +
                     "ON CONFLICT (order_id) DO UPDATE SET " +
                     "trader_id = EXCLUDED.trader_id, " +
                     "stock_symbol = EXCLUDED.stock_symbol, " +
                     "quantity = EXCLUDED.quantity, " +
                     "price = EXCLUDED.price, " +
                     "type = EXCLUDED.type";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, order.getOrderId());
            pstmt.setInt(2, order.getTraderId());
            pstmt.setString(3, order.getStockSymbol());
            pstmt.setInt(4, order.getQuantity());
            pstmt.setDouble(5, order.getPrice());
            pstmt.setString(6, order.getType());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error saving order to DB: " + e.getMessage());
        }
    }

    public static List<Order> loadOrders() {
        List<Order> orders = new ArrayList<>();
        String sql = "SELECT * FROM orders ORDER BY order_id";
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                orders.add(new Order(
                        rs.getInt("order_id"),
                        rs.getInt("trader_id"),
                        rs.getString("stock_symbol"),
                        rs.getInt("quantity"),
                        rs.getDouble("price"),
                        rs.getString("type")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error loading orders from DB: " + e.getMessage());
        }
        return orders;
    }

    // CRUD FOR TRANSACTIONS
    public static void saveTransaction(Transaction transaction) {
        String sql = "INSERT INTO transactions (buy_order_id, sell_order_id, stock_symbol, quantity, price) " +
                     "VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, transaction.getBuyOrderId());
            pstmt.setInt(2, transaction.getSellOrderId());
            pstmt.setString(3, transaction.getStockSymbol());
            pstmt.setInt(4, transaction.getQuantity());
            pstmt.setDouble(5, transaction.getPrice());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error saving transaction to DB: " + e.getMessage());
        }
    }

    public static List<Transaction> loadTransactions() {
        List<Transaction> transactions = new ArrayList<>();
        String sql = "SELECT * FROM transactions ORDER BY transaction_id";
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                transactions.add(new Transaction(
                        rs.getInt("buy_order_id"),
                        rs.getInt("sell_order_id"),
                        rs.getString("stock_symbol"),
                        rs.getInt("quantity"),
                        rs.getDouble("price")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error loading transactions from DB: " + e.getMessage());
        }
        return transactions;
    }
}
