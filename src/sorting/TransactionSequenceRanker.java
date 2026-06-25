package sorting;

public class TransactionSequenceRanker {

    public void sequenceTransactions(int[] arr) {

        int max = getMaxSequenceId(arr);

        for(int exp=1;
            max/exp > 0;
            exp *= 10) {

            groupSequentially(
                    arr,
                    exp);
        }
    }

    private int getMaxSequenceId(
            int[] arr) {

        int max = arr[0];

        for(int value : arr) {

            if(value > max)
                max = value;
        }

        return max;
    }

    private void groupSequentially(
            int[] arr,
            int exp) {

        int n = arr.length;

        int[] output =
                new int[n];

        int[] count =
                new int[10];

        for(int i=0;
            i<n;
            i++) {

            count[(arr[i]/exp)%10]++;
        }

        for(int i=1;
            i<10;
            i++) {

            count[i]
                    +=
                    count[i-1];
        }

        for(int i=n-1;
            i>=0;
            i--) {

            output[
                    count[
                            (arr[i]/exp)%10
                            ] - 1
                    ]
                    = arr[i];

            count[
                    (arr[i]/exp)%10
                    ]--;
        }

        System.arraycopy(
                output,
                0,
                arr,
                0,
                n);
    }
}
