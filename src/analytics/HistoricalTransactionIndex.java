package analytics;

public class HistoricalTransactionIndex {

    private class IndexNode {

        int[] keys;
        IndexNode[] children;
        boolean leaf;
        int numberOfKeys;

        IndexNode(int degree, boolean leaf) {
            this.leaf = leaf;
            keys = new int[2 * degree - 1];
            children = new IndexNode[2 * degree];
        }
    }
}
