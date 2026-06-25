package performance;

public class Benchmark {

    public long start() {

        return System.nanoTime();
    }

    public long stop(long start) {

        return System.nanoTime() - start;
    }
}