package analytics;

public class VolumeAccumulator {

    private int[] tree;
    private int size;

    public VolumeAccumulator(int size) {

        this.size = size;

        tree =
                new int[size + 1];
    }

    public void addVolume(int index,
                       int value) {

        while(index <= size) {

            tree[index] += value;

            index +=
                    index & (-index);
        }
    }

    public int getAccumulatedVolume(int index) {

        int sum = 0;

        while(index > 0) {

            sum += tree[index];

            index -=
                    index & (-index);
        }

        return sum;
    }

    public int getVolumeInInterval(int left,
                          int right) {

        return getAccumulatedVolume(right)
                - getAccumulatedVolume(left - 1);
    }

    public void displayVolumeDistribution() {

        System.out.println(
                "\nVolume Accumulator:");

        for(int i = 1;
            i <= size;
            i++) {

            System.out.print(
                    tree[i] + " ");
        }

        System.out.println();
    }
}
