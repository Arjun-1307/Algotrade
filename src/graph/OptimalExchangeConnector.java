package graph;

import java.util.*;

public class OptimalExchangeConnector {

    private int vertices;

    public OptimalExchangeConnector(
            int vertices) {

        this.vertices = vertices;
    }

    class ConnectivityTracker {

        int[] parent;
        int[] rank;

        ConnectivityTracker(int n) {

            parent = new int[n];
            rank = new int[n];

            for(int i=0;i<n;i++) {

                parent[i] = i;
            }
        }

        int findRepresentative(int x) {

            if(parent[x] != x) {

                parent[x] =
                        findRepresentative(parent[x]);
            }

            return parent[x];
        }

        void connectGroups(
                int x,
                int y) {

            int rootX =
                    findRepresentative(x);

            int rootY =
                    findRepresentative(y);

            if(rootX == rootY)
                return;

            if(rank[rootX]
               < rank[rootY]) {

                parent[rootX]
                        = rootY;
            }

            else if(rank[rootX]
                    > rank[rootY]) {

                parent[rootY]
                        = rootX;
            }

            else {

                parent[rootY]
                        = rootX;

                rank[rootX]++;
            }
        }
    }

    public void optimizeExchangeConnectivity(
            List<Edge> edges) {

        Collections.sort(edges);

        ConnectivityTracker tracker =
                new ConnectivityTracker(
                        vertices);

        int totalCost = 0;

        System.out.println(
                "\nOptimal Exchange Connectivity Plan:");

        for(Edge edge : edges) {

            int source =
                    edge.getSource();

            int destination =
                    edge.getDestination();

            if(tracker.findRepresentative(source)
               !=
               tracker.findRepresentative(destination)) {

                tracker.connectGroups(
                        source,
                        destination);

                System.out.println(
                        source
                        + " - "
                        + destination
                        + " : "
                        + edge.getWeight());

                totalCost +=
                        edge.getWeight();
            }
        }

        System.out.println(
                "Total Connection Cost: "
                + totalCost);
    }
}
