package sorting;

import java.util.List;
import model.Stock;

public class MarketCapRanker {

    public void rankByMarketCap(
            List<Stock> stocks) {

        int n = stocks.size();

        for(int i=n/2-1;
            i>=0;
            i--) {

            adjustRankHierarchy(
                    stocks,
                    n,
                    i);
        }

        for(int i=n-1;
            i>0;
            i--) {

            Stock temp =
                    stocks.get(0);

            stocks.set(
                    0,
                    stocks.get(i));

            stocks.set(
                    i,
                    temp);

            adjustRankHierarchy(
                    stocks,
                    i,
                    0);
        }
    }

    private void adjustRankHierarchy(
            List<Stock> stocks,
            int n,
            int root) {

        int largest = root;

        int left =
                2 * root + 1;

        int right =
                2 * root + 2;

        if(left < n
                &&
           stocks.get(left)
                 .getMarketCap()

           >

           stocks.get(largest)
                 .getMarketCap()) {

            largest = left;
        }

        if(right < n
                &&
           stocks.get(right)
                 .getMarketCap()

           >

           stocks.get(largest)
                 .getMarketCap()) {

            largest = right;
        }

        if(largest != root) {

            Stock swap =
                    stocks.get(root);

            stocks.set(
                    root,
                    stocks.get(largest));

            stocks.set(
                    largest,
                    swap);

            adjustRankHierarchy(
                    stocks,
                    n,
                    largest);
        }
    }
}
