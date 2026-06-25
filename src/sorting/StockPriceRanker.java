package sorting;

import java.util.List;
import model.Stock;

public class StockPriceRanker {

    public void rankByPrice(List<Stock> stocks){

        pivotBasedRank(stocks,
                  0,
                  stocks.size()-1);
    }

    private void pivotBasedRank(List<Stock> arr,
                           int low,
                           int high){

        if(low < high){

            int pi =
                    splitByPivotPrice(arr,low,high);

            pivotBasedRank(arr,low,pi-1);
            pivotBasedRank(arr,pi+1,high);
        }
    }

    private int splitByPivotPrice(List<Stock> arr,
                                  int low,
                                  int high){

        double pivot =
                arr.get(high).getPrice();

        int i = low-1;

        for(int j=low;j<high;j++){

            if(arr.get(j).getPrice() <= pivot){

                i++;

                Stock temp=arr.get(i);
                arr.set(i,arr.get(j));
                arr.set(j,temp);
            }
        }

        Stock temp=arr.get(i+1);
        arr.set(i+1,arr.get(high));
        arr.set(high,temp);

        return i+1;
    }
}
