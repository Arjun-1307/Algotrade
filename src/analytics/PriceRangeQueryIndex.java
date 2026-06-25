package analytics;

import java.util.ArrayList;
import java.util.List;

public class PriceRangeQueryIndex {

    private class IndexNode {

        List<Integer> keys;
        List<IndexNode> children;
        boolean leaf;

        IndexNode(boolean leaf) {
            this.leaf = leaf;
            keys = new ArrayList<>();
            children = new ArrayList<>();
        }
    }
}
