package optimization;

import java.util.Arrays;

public class FractionalPortfolioOptimizer {

    public static class Asset {

        int value;
        int weight;

        public Asset(int value,
              int weight) {

            this.value = value;
            this.weight = weight;
        }
    }

    public double optimizeFractionalAllocation(
            Asset[] items,
            int capacity) {

        Arrays.sort(
                items,
                (a,b) -> Double.compare(
                        (double)b.value/b.weight,
                        (double)a.value/a.weight));

        double totalValue = 0;

        for(Asset item : items) {

            if(capacity >= item.weight) {

                capacity -= item.weight;

                totalValue += item.value;
            }

            else {

                totalValue +=
                        item.value *
                        ((double)capacity
                         / item.weight);

                break;
            }
        }

        return totalValue;
    }
}
