package dashboard;

public class AlgorithmPerformanceDashboard {

    public void showPerformance() {

        System.out.println(
                "\n===== PERFORMANCE =====");

        System.out.println(
                "Registry Search : O(log n)");

        System.out.println(
                "Sequential Search : O(n)");

        System.out.println(
                "Stock Ranking : O(n log n)");

        System.out.println(
                "Stock Price Ranking : O(n log n)");

        System.out.println(
                "Market Cap Ranking : O(n log n)");

        System.out.println(
                "Price Interval Query : O(log n)");

        System.out.println(
                "Volume Accumulator Query : O(log n)");

        System.out.println(
                "Optimal Order Router : O(V²)");

        System.out.println(
                "Arbitrage Detector : O(VE)");

        System.out.println(
                "Multi-Exchange Arbitrage Finder : O(V³)");
    }
}