package sorting;

import java.util.ArrayList;
import java.util.List;
import model.Stock;

public class StockRanker {

    public void rankByPrice(List<Stock> stocks) {

        if(stocks.size() <= 1)
            return;

        splitAndRank(stocks, 0, stocks.size() - 1);
    }

    private void splitAndRank(
            List<Stock> stocks,
            int left,
            int right) {

        if(left < right) {

            int mid =
                    (left + right) / 2;

            splitAndRank(
                    stocks,
                    left,
                    mid);

            splitAndRank(
                    stocks,
                    mid + 1,
                    right);

            combineRankings(
                    stocks,
                    left,
                    mid,
                    right);
        }
    }

    private void combineRankings(
            List<Stock> stocks,
            int left,
            int mid,
            int right) {

        List<Stock> temp =
                new ArrayList<>();

        int i = left;
        int j = mid + 1;

        while(i <= mid &&
              j <= right) {

            if(stocks.get(i).getPrice()
                    <=
               stocks.get(j).getPrice()) {

                temp.add(
                        stocks.get(i++));
            }
            else {

                temp.add(
                        stocks.get(j++));
            }
        }

        while(i <= mid)
            temp.add(stocks.get(i++));

        while(j <= right)
            temp.add(stocks.get(j++));

        for(int k=0;
            k<temp.size();
            k++) {

            stocks.set(
                    left+k,
                    temp.get(k));
        }
    }
}
