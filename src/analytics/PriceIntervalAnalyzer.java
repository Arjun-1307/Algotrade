package analytics;

public class PriceIntervalAnalyzer {

    private double[] tree;
    private double[] prices;
    private int n;

    public PriceIntervalAnalyzer(double[] prices) {

        this.prices = prices;
        this.n = prices.length;

        tree = new double[4 * n];

        initializePriceIntervals(0, 0, n - 1);
    }

    private void initializePriceIntervals(int node,
                       int start,
                       int end) {

        if(start == end) {

            tree[node] = prices[start];
        }
        else {

            int mid =
                    (start + end) / 2;

            initializePriceIntervals(
                    2 * node + 1,
                    start,
                    mid);

            initializePriceIntervals(
                    2 * node + 2,
                    mid + 1,
                    end);

            tree[node] =
                    Math.max(
                            tree[2 * node + 1],
                            tree[2 * node + 2]);
        }
    }

    public double getMaxPriceInInterval(int left,
                           int right) {

        return analyzeInterval(
                0,
                0,
                n - 1,
                left,
                right);
    }

    private double analyzeInterval(int node,
                         int start,
                         int end,
                         int left,
                         int right) {

        if(right < start ||
                left > end) {

            return Double.MIN_VALUE;
        }

        if(left <= start &&
                end <= right) {

            return tree[node];
        }

        int mid =
                (start + end) / 2;

        return Math.max(

                analyzeInterval(
                        2 * node + 1,
                        start,
                        mid,
                        left,
                        right),

                analyzeInterval(
                        2 * node + 2,
                        mid + 1,
                        end,
                        left,
                        right)
        );
    }

    public void displayPrices() {

        System.out.println(
                "\nStock Prices:");

        for(double price : prices) {

            System.out.print(
                    price + " ");
        }

        System.out.println();
    }
}
