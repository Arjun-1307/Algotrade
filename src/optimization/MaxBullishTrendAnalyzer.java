package optimization;

public class MaxBullishTrendAnalyzer {

    public int findLongestBullishTrendLength(
            int[] prices) {

        int n =
                prices.length;

        int[] lis =
                new int[n];

        for(int i=0;
            i<n;
            i++) {

            lis[i] = 1;
        }

        for(int i=1;
            i<n;
            i++) {

            for(int j=0;
                j<i;
                j++) {

                if(prices[i]
                   > prices[j]

                   &&

                   lis[i]
                   <
                   lis[j] + 1) {

                    lis[i]
                            =
                            lis[j] + 1;
                }
            }
        }

        int max = 0;

        for(int value : lis) {

            max =
                    Math.max(
                            max,
                            value);
        }

        return max;
    }
}
