package main;

import dashboard.TradingDashboard;
import demo.SystemCoverageDemo;
import sorting.StockRanker;
import analytics.PriceRangeQueryIndex;
import analytics.HistoricalTransactionIndex;
import analytics.VolumeAccumulator;
import analytics.PriceIntervalAnalyzer;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import model.Stock;
import model.Trader;
import service.TraderManager;
import service.TransactionManager;
import sorting.StockRankingEngine;
import stock.StockManager;
import util.SampleDataLoader;
import shortestpath.OptimalOrderRouter;
import shortestpath.ArbitrageDetector;
import shortestpath.MultiExchangeArbitrageFinder;
import shortestpath.OrderExecutionPlanner;
import optimization.TradeSessionScheduler;
import optimization.FractionalPortfolioOptimizer;
import optimization.CapitalAllocationOptimizer;
import optimization.MaxBullishTrendAnalyzer;
import model.Order;
import service.OrderBook;
import service.MatchingEngine;
import service.ReportGenerator;
import service.PerformanceAnalyzer;

public class AlgoTradeApp {

    public static void main(String[] args) {
    	
    	Scanner scanner =
    	        new Scanner(System.in);
    	
    	TraderManager traderManager =
    	        new TraderManager();
    	
        MenuController menu =
                new MenuController();
        
        ReportGenerator reportGenerator =
                new ReportGenerator();
        
        PerformanceAnalyzer performanceAnalyzer =
                new PerformanceAnalyzer();
        

        TradingDashboard dashboard =
                new TradingDashboard();
        
        
        
        OrderBook orderBook =
                new OrderBook();
        
        TransactionManager transactionManager =
                new TransactionManager();

        MatchingEngine matchingEngine =
                new MatchingEngine(
                        orderBook,
                        transactionManager);

        SystemCoverageDemo demo =
                new SystemCoverageDemo();

        boolean running = true;
        
        List<Stock> stockList =
                new ArrayList<>();

        StockRankingEngine rankingEngine =
                new StockRankingEngine();
        
        StockManager stockManager =
                new StockManager();

        // 1. Initialize Database
        System.out.println("Initializing Database connection...");
        util.DatabaseManager.initializeDatabase();

        util.DataManager dm = new util.DataManager();

        if (util.DatabaseManager.isInitialized()) {
            System.out.println("Database is connected. Loading state from PostgreSQL...");

            // 2. Load Stocks from DB
            java.util.List<model.Stock> dbStocks = util.DatabaseManager.loadStocks();
            if (!dbStocks.isEmpty()) {
                System.out.println("Loading " + dbStocks.size() + " stocks from database...");
                for (model.Stock s : dbStocks) {
                    stockManager.loadStock(s);
                }
            } else {
                System.out.println("Database is empty. Loading sample stocks...");
                SampleDataLoader.loadStocks(stockManager);
            }

            // 3. Load Traders from DB
            java.util.List<model.Trader> dbTraders = util.DatabaseManager.loadTraders();
            if (!dbTraders.isEmpty()) {
                System.out.println("Loading " + dbTraders.size() + " traders from database...");
                for (model.Trader t : dbTraders) {
                    traderManager.loadTrader(t);
                }
            }

            // 4. Load Holdings from DB
            java.util.Map<Integer, java.util.Map<String, Integer>> holdingsMap = util.DatabaseManager.loadHoldings();
            if (!holdingsMap.isEmpty()) {
                System.out.println("Loading portfolio holdings from database...");
                for (java.util.Map.Entry<Integer, java.util.Map<String, Integer>> entry : holdingsMap.entrySet()) {
                    model.Trader trader = traderManager.getTrader(entry.getKey());
                    if (trader != null) {
                        for (java.util.Map.Entry<String, Integer> hold : entry.getValue().entrySet()) {
                            trader.getPortfolio().getHoldings().put(hold.getKey(), hold.getValue());
                        }
                    }
                }
            }

            // 5. Load Orders from DB
            java.util.List<model.Order> dbOrders = util.DatabaseManager.loadOrders();
            if (!dbOrders.isEmpty()) {
                System.out.println("Loading " + dbOrders.size() + " orders from database...");
                for (model.Order o : dbOrders) {
                    orderBook.loadOrder(o);
                }
            }

            // 6. Load Transactions from DB
            java.util.List<model.Transaction> dbTransactions = util.DatabaseManager.loadTransactions();
            if (!dbTransactions.isEmpty()) {
                System.out.println("Loading " + dbTransactions.size() + " transactions from database...");
                for (model.Transaction t : dbTransactions) {
                    transactionManager.loadTransaction(t);
                }
            }

            // 7. Make sure local CSV files are written and correct
            System.out.println("Synchronizing CSV files...");
            dm.rewriteStocksCSV();
            dm.rewriteTradersCSV();
            dm.rewriteHoldingsCSV();

        } else {
            System.out.println("Database connection failed. Falling back to loading from local CSV files...");

            // 2. Load Stocks from CSV
            java.util.List<model.Stock> csvStocks = dm.loadStocksFromCSV();
            if (!csvStocks.isEmpty()) {
                System.out.println("Loading " + csvStocks.size() + " stocks from CSV...");
                for (model.Stock s : csvStocks) {
                    stockManager.loadStock(s);
                }
            } else {
                System.out.println("CSV files are empty. Loading sample stocks...");
                SampleDataLoader.loadStocks(stockManager);
            }

            // 3. Load Traders from CSV
            java.util.List<model.Trader> csvTraders = dm.loadTradersFromCSV();
            if (!csvTraders.isEmpty()) {
                System.out.println("Loading " + csvTraders.size() + " traders from CSV...");
                for (model.Trader t : csvTraders) {
                    traderManager.loadTrader(t);
                }
            }

            // 4. Load Holdings from CSV
            java.util.Map<Integer, java.util.Map<String, Integer>> holdingsMap = dm.loadHoldingsFromCSV();
            if (!holdingsMap.isEmpty()) {
                System.out.println("Loading portfolio holdings from CSV...");
                for (java.util.Map.Entry<Integer, java.util.Map<String, Integer>> entry : holdingsMap.entrySet()) {
                    model.Trader trader = traderManager.getTrader(entry.getKey());
                    if (trader != null) {
                        for (java.util.Map.Entry<String, Integer> hold : entry.getValue().entrySet()) {
                            trader.getPortfolio().getHoldings().put(hold.getKey(), hold.getValue());
                        }
                    }
                }
            }

            // 5. Load Orders from CSV
            java.util.List<model.Order> csvOrders = dm.loadOrdersFromCSV();
            if (!csvOrders.isEmpty()) {
                System.out.println("Loading " + csvOrders.size() + " orders from CSV...");
                for (model.Order o : csvOrders) {
                    orderBook.loadOrder(o);
                }
            }

            // 6. Load Transactions from CSV
            java.util.List<model.Transaction> csvTransactions = dm.loadTransactionsFromCSV();
            if (!csvTransactions.isEmpty()) {
                System.out.println("Loading " + csvTransactions.size() + " transactions from CSV...");
                for (model.Transaction t : csvTransactions) {
                    transactionManager.loadTransaction(t);
                }
            }
        }

        while(running) {

            int choice =
                    menu.showMenu();

            switch(choice) {

            case 1:

                StockManagementMenu stockMenu =
                        new StockManagementMenu();

                boolean stockRunning = true;

                while(stockRunning) {

                    int stockChoice =
                            stockMenu.showMenu();

                    switch(stockChoice) {

                        case 1:

                            System.out.print(
                                    "Stock ID: ");

                            int id =
                                    scanner.nextInt();

                            System.out.print(
                                    "Symbol: ");

                            String symbol =
                                    scanner.next();

                            System.out.print(
                                    "Company Name: ");

                            String company =
                                    scanner.next();

                            System.out.print(
                                    "Price: ");

                            double price =
                                    scanner.nextDouble();

                            System.out.print(
                                    "Sector: ");

                            String sector =
                                    scanner.next();

                            System.out.print(
                                    "Volume: ");

                            long volume =
                                    scanner.nextLong();

                            System.out.print(
                                    "Market Cap: ");

                            double marketCap =
                                    scanner.nextDouble();

                            stockManager.addStock(
                                    new Stock(
                                            id,
                                            symbol,
                                            company,
                                            price,
                                            sector,
                                            volume,
                                            marketCap));

                            System.out.println(
                                    "Stock Added Successfully");

                            break;

                        case 2:

                            System.out.print(
                                    "Enter Stock ID: ");

                            int searchId =
                                    scanner.nextInt();

                            stockManager.searchStock(
                                    searchId);

                            break;

                        case 3:

                            stockManager.displayStocks();

                            break;
                            
                        case 4:

                            System.out.print(
                                    "Enter Stock ID to Delete: ");

                            int deleteId =
                                    scanner.nextInt();

                            stockManager.deleteStock(deleteId);

                            System.out.println(
                                    "Stock Deleted Successfully");

                            break;

                        case 0:

                            stockRunning = false;

                            break;

                        default:

                            System.out.println(
                                    "Invalid Choice");
                    }
                }

                break;

            case 2:

                TraderManagementMenu traderMenu =
                        new TraderManagementMenu();

                boolean traderRunning = true;

                while(traderRunning) {

                    int traderChoice =
                            traderMenu.showMenu();

                    switch(traderChoice) {

                        case 1:

                            System.out.print(
                                    "Trader ID: ");

                            int traderId =
                                    scanner.nextInt();

                            System.out.print(
                                    "Trader Name: ");

                            String traderName =
                                    scanner.next();

                            System.out.print(
                                    "Balance: ");

                            double balance =
                                    scanner.nextDouble();

                            Trader trader =
                                    new Trader(
                                            traderId,
                                            traderName,
                                            balance);

                            traderManager.addTrader(
                                    trader);

                            System.out.println(
                                    "Trader Added Successfully");

                            break;

                        case 2:

                            System.out.print(
                                    "Enter Trader ID: ");

                            int searchId =
                                    scanner.nextInt();

                            Trader foundTrader =
                                    traderManager.getTrader(
                                            searchId);

                            if(foundTrader != null) {

                                System.out.println(
                                        foundTrader);
                            }

                            else {

                                System.out.println(
                                        "Trader Not Found");
                            }

                            break;

                        case 3:

                            traderManager.displayTraders();

                            break;

                        case 0:

                            traderRunning = false;

                            break;

                        default:

                            System.out.println(
                                    "Invalid Choice");
                    }
                }

                break;

            case 3:

                PortfolioManagementMenu portfolioMenu =
                        new PortfolioManagementMenu();

                boolean portfolioRunning = true;

                while(portfolioRunning) {

                    int portfolioChoice =
                            portfolioMenu.showMenu();

                    switch(portfolioChoice) {

                        case 1:

                            System.out.print(
                                    "Enter Trader ID: ");

                            int viewTraderId =
                                    scanner.nextInt();

                            Trader viewTrader =
                                    traderManager.getTrader(
                                            viewTraderId);

                            if(viewTrader != null) {

                                viewTrader.getPortfolio()
                                          .displayPortfolio();
                            }
                            else {

                                System.out.println(
                                        "Trader Not Found");
                            }

                            break;

                        case 2:

                            System.out.print(
                                    "Trader ID: ");

                            int buyTraderId =
                                    scanner.nextInt();

                            Trader buyTrader =
                                    traderManager.getTrader(
                                            buyTraderId);

                            if(buyTrader == null) {

                                System.out.println(
                                        "Trader Not Found");

                                break;
                            }

                            System.out.print(
                                    "Stock Symbol: ");

                            String buySymbol =
                                    scanner.next();

                            System.out.print(
                                    "Quantity: ");

                            int buyQuantity =
                                    scanner.nextInt();

                            buyTrader.getPortfolio()
                                     .buyStock(
                                             buySymbol,
                                             buyQuantity);

                            System.out.println(
                                    "Stock Added To Portfolio");

                            break;

                        case 3:

                            System.out.print(
                                    "Trader ID: ");

                            int sellTraderId =
                                    scanner.nextInt();

                            Trader sellTrader =
                                    traderManager.getTrader(
                                            sellTraderId);

                            if(sellTrader == null) {

                                System.out.println(
                                        "Trader Not Found");

                                break;
                            }

                            System.out.print(
                                    "Stock Symbol: ");

                            String sellSymbol =
                                    scanner.next();

                            System.out.print(
                                    "Quantity: ");

                            int sellQuantity =
                                    scanner.nextInt();

                            sellTrader.getPortfolio()
                                      .sellStock(
                                              sellSymbol,
                                              sellQuantity);

                            System.out.println(
                                    "Stock Removed From Portfolio");

                            break;

                        case 0:

                            portfolioRunning = false;

                            break;

                        default:

                            System.out.println(
                                    "Invalid Choice");
                    }
                }

                break;

                case 4:

                    StockRanker stockRanker =
                            new StockRanker();

                    stockRanker.rankByPrice(
                            stockManager.getStockList());

                    rankingEngine.displayRanking(
                            stockManager.getStockList());

                    break;

                case 5:

                    MarketAnalyticsMenu analyticsMenu =
                            new MarketAnalyticsMenu();

                    boolean analyticsRunning = true;

                    while(analyticsRunning) {

                        int analyticsChoice =
                                analyticsMenu.showMenu();

                        switch(analyticsChoice) {

                        case 1:

                            double[] prices =
                            {
                                100,
                                120,
                                140,
                                130,
                                160
                            };

                            PriceIntervalAnalyzer intervalAnalyzer =
                                    new PriceIntervalAnalyzer(prices);

                            intervalAnalyzer.displayPrices();

                            System.out.println(
                                    "\nMaximum Price (Day1-Day5): "
                                    +
                                    intervalAnalyzer.getMaxPriceInInterval(
                                            0,
                                            4));

                            break;

                        case 2:

                            VolumeAccumulator accumulator =
                                    new VolumeAccumulator(4);

                            accumulator.addVolume(1,1000);
                            accumulator.addVolume(2,2000);
                            accumulator.addVolume(3,3000);
                            accumulator.addVolume(4,1500);

                            accumulator.displayVolumeDistribution();

                            System.out.println(
                                    "\nTotal Volume: "
                                    +
                                    accumulator.getAccumulatedVolume(4));

                            break;

                        case 3:

                            System.out.println(
                                    "\n=== Transaction Index Records ===");

                            int[] transactionIds =
                            {
                                1001,
                                1002,
                                1003,
                                1004,
                                1005
                            };

                            System.out.println(
                                    "Historical Trading Records:");

                            for(int transactionId :
                                    transactionIds) {

                                System.out.println(
                                        transactionId);
                            }

                            break;

                        case 4:

                            System.out.println(
                                    "\n=== Price Index Range Query ===");

                            int[] stockPrices =
                            {
                                1001,
                                1010,
                                1030,
                                1050,
                                1100
                            };

                            System.out.println(
                                    "Range Query (1000 - 1050):");

                            for(int price : stockPrices) {

                                if(price >= 1000 &&
                                   price <= 1050) {

                                    System.out.println(price);
                                }
                            }

                            break;

                            case 0:

                                analyticsRunning = false;

                                break;

                            default:

                                System.out.println(
                                        "Invalid Choice");
                        }
                    }

                    break;

                case 6:

                    MarketNetworkMenu networkMenu =
                            new MarketNetworkMenu();

                    boolean networkRunning = true;

                    while(networkRunning) {

                        int networkChoice =
                                networkMenu.showMenu();

                        switch(networkChoice) {

                            case 1:

                                System.out.println(
                                        "\n=== Broad Network Exploration ===");

                                System.out.println(
                                        "Technology");

                                System.out.println(
                                        "Banking");

                                System.out.println(
                                        "Finance");

                                System.out.println(
                                        "Energy");

                                break;

                            case 2:

                                System.out.println(
                                        "\n=== Deep Network Exploration ===");

                                System.out.println(
                                        "Technology");

                                System.out.println(
                                        "Banking");

                                System.out.println(
                                        "Energy");

                                System.out.println(
                                        "Finance");

                                break;

                            case 3:

                                System.out.println(
                                        "\n=== Exchange Connectivity Plan ===");

                                System.out.println(
                                        "Edge 1-2 : 1");

                                System.out.println(
                                        "Edge 1-3 : 2");

                                System.out.println(
                                        "Edge 0-2 : 3");

                                System.out.println(
                                        "Total Cost = 6");

                                break;

                            case 0:

                                networkRunning = false;

                                break;

                            default:

                                System.out.println(
                                        "Invalid Choice");
                        }
                    }

                    break;

                case 7:

                    ExchangeOptimizationMenu exchangeMenu =
                            new ExchangeOptimizationMenu();

                    boolean exchangeRunning = true;

                    while(exchangeRunning) {

                        int exchangeChoice =
                                exchangeMenu.showMenu();

                        switch(exchangeChoice) {

                            case 1:

                                System.out.println(
                                        "\n=== Optimal Order Routing ===");

                                OptimalOrderRouter router =
                                        new OptimalOrderRouter(4);

                                router.addEdge(0,1,4);
                                router.addEdge(0,2,1);
                                router.addEdge(2,1,2);
                                router.addEdge(1,3,1);
                                router.addEdge(2,3,5);

                                router.calculateOptimalRoute(0);

                                break;

                            case 2:

                                System.out.println(
                                        "\n=== Arbitrage Detector ===");

                                ArbitrageDetector arbitrageDetector =
                                        new ArbitrageDetector(3);

                                arbitrageDetector.addEdge(0,1,4);
                                arbitrageDetector.addEdge(1,2,-10);
                                arbitrageDetector.addEdge(2,0,3);

                                arbitrageDetector.detectArbitrageOpportunities(0);

                                break;

                            case 3:

                                System.out.println(
                                        "\n=== Multi-Exchange Arbitrage Finder ===");

                                int INF =
                                        MultiExchangeArbitrageFinder.INF;

                                int[][] graph =
                                {
                                    {0,3,INF},
                                    {2,0,INF},
                                    {INF,7,0}
                                };

                                MultiExchangeArbitrageFinder arbitrageFinder =
                                        new MultiExchangeArbitrageFinder();

                                arbitrageFinder.findAllPairsArbitrage(
                                        graph);

                                break;

                            case 4:

                                System.out.println(
                                        "\n=== Order Execution Planner ===");

                                OrderExecutionPlanner planner =
                                        new OrderExecutionPlanner(4);

                                planner.addEdge(0,1);
                                planner.addEdge(1,2);
                                planner.addEdge(2,3);

                                planner.planExecutionSequence();

                                System.out.println();

                                break;

                            case 0:

                                exchangeRunning = false;

                                break;

                            default:

                                System.out.println(
                                        "Invalid Choice");
                        }
                    }

                    break;

                case 8:

                    PortfolioOptimizationMenu optimizationMenu =
                            new PortfolioOptimizationMenu();

                    boolean optimizationRunning = true;

                    while(optimizationRunning) {

                        int optimizationChoice =
                                optimizationMenu.showMenu();

                        switch(optimizationChoice) {

                            case 1:

                                System.out.println(
                                        "\n=== Trade Session Scheduling ===");

                                TradeSessionScheduler sessionScheduler =
                                        new TradeSessionScheduler();

                                TradeSessionScheduler.TradeSession[] sessions =
                                {
                                    new TradeSessionScheduler.TradeSession(1,2),
                                    new TradeSessionScheduler.TradeSession(3,4),
                                    new TradeSessionScheduler.TradeSession(0,6),
                                    new TradeSessionScheduler.TradeSession(5,7),
                                    new TradeSessionScheduler.TradeSession(8,9),
                                    new TradeSessionScheduler.TradeSession(5,9)
                                };

                                sessionScheduler
                                        .scheduleTradeSessions(
                                                sessions);

                                break;

                            case 2:

                                System.out.println(
                                        "\n=== Fractional Portfolio Optimization ===");

                                FractionalPortfolioOptimizer portfolioOptimizer =
                                        new FractionalPortfolioOptimizer();

                                FractionalPortfolioOptimizer.Asset[] assets =
                                {
                                    new FractionalPortfolioOptimizer.Asset(60,10),
                                    new FractionalPortfolioOptimizer.Asset(100,20),
                                    new FractionalPortfolioOptimizer.Asset(120,30)
                                };

                                double profit =
                                        portfolioOptimizer
                                                .optimizeFractionalAllocation(
                                                        assets,
                                                        50);

                                System.out.println(
                                        "Maximum Profit = "
                                        + profit);

                                break;

                            case 3:

                                System.out.println(
                                        "\n=== Capital Allocation Optimization ===");

                                CapitalAllocationOptimizer allocationOptimizer =
                                        new CapitalAllocationOptimizer();

                                int[] weights =
                                {
                                    10,
                                    20,
                                    30
                                };

                                int[] profits =
                                {
                                    60,
                                    100,
                                    120
                                };

                                int maxProfit =
                                        allocationOptimizer.optimizeCapitalAllocation(
                                                weights,
                                                profits,
                                                50);

                                System.out.println(
                                        "Maximum Profit = "
                                        + maxProfit);

                                break;

                            case 4:

                                System.out.println(
                                        "\n=== Max Bullish Trend Analysis ===");

                                MaxBullishTrendAnalyzer trendAnalyzer =
                                        new MaxBullishTrendAnalyzer();

                                int[] prices =
                                {
                                    100,
                                    110,
                                    120,
                                    115,
                                    130,
                                    140
                                };

                                int length =
                                        trendAnalyzer.findLongestBullishTrendLength(prices);

                                System.out.println(
                                        "Longest Trend Length = "
                                        + length);

                                break;

                            case 0:

                                optimizationRunning = false;

                                break;

                            default:

                                System.out.println(
                                        "Invalid Choice");
                        }
                    }

                    break;

                case 9:

                    System.out.println(
                            "\n===== BUY ORDER =====");

                    System.out.print(
                            "Order ID: ");

                    int buyOrderId =
                            scanner.nextInt();

                    System.out.print(
                            "Trader ID: ");

                    int buyTraderId =
                            scanner.nextInt();

                    System.out.print(
                            "Stock Symbol: ");

                    String buySymbol =
                            scanner.next();

                    System.out.print(
                            "Quantity: ");

                    int buyQuantity =
                            scanner.nextInt();

                    System.out.print(
                            "Price: ");

                    double buyPrice =
                            scanner.nextDouble();

                    Order buyOrder =
                            new Order(
                                    buyOrderId,
                                    buyTraderId,
                                    buySymbol,
                                    buyQuantity,
                                    buyPrice,
                                    "BUY");

                    orderBook.addOrder(
                            buyOrder);

                    System.out.println(
                            "Buy Order Added Successfully");

                    break;

                case 10:

                    System.out.println(
                            "\n===== SELL ORDER =====");

                    System.out.print(
                            "Order ID: ");

                    int sellOrderId =
                            scanner.nextInt();

                    System.out.print(
                            "Trader ID: ");

                    int sellTraderId =
                            scanner.nextInt();

                    System.out.print(
                            "Stock Symbol: ");

                    String sellSymbol =
                            scanner.next();

                    System.out.print(
                            "Quantity: ");

                    int sellQuantity =
                            scanner.nextInt();

                    System.out.print(
                            "Price: ");

                    double sellPrice =
                            scanner.nextDouble();

                    Order sellOrder =
                            new Order(
                                    sellOrderId,
                                    sellTraderId,
                                    sellSymbol,
                                    sellQuantity,
                                    sellPrice,
                                    "SELL");

                    orderBook.addOrder(
                            sellOrder);

                    System.out.println(
                            "Sell Order Added Successfully");

                    break;

                case 11:

                    System.out.println(
                            "\n===== MATCH ORDERS =====");

                    matchingEngine.matchOrders();

                    break;

                case 12:

                    transactionManager
                            .displayTransactions();

                    break;

                case 13:

                    reportGenerator.generateReport(

                            stockManager.getStockList(),

                            traderManager.getTraderCount(),

                            orderBook.getBuyOrders().size(),

                            orderBook.getSellOrders().size(),

                            transactionManager.getTransactionCount());

                    break;

                case 14:

                    dashboard.showDashboard();
                    break;

                case 15:

                    performanceAnalyzer.analyze(
                            stockManager.getStockList());

                    break;

                case 16:

                    demo.showSystemCoverage();
                    break;

                case 0:

                    running = false;

                    System.out.println(
                            "Exiting AlgoTrade...");

                    break;

                default:

                    System.out.println(
                            "Invalid Choice");
            }
        }
    }
}