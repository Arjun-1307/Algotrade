package graph;

import java.util.Arrays;

public class MinCostNetworkOptimizer {

    private int vertices;

    public MinCostNetworkOptimizer(
            int vertices) {

        this.vertices = vertices;
    }

    private int findLowestCostNode(
            int[] key,
            boolean[] mstSet) {

        int min =
                Integer.MAX_VALUE;

        int minIndex = -1;

        for(int v=0;
            v<vertices;
            v++) {

            if(!mstSet[v]
               &&
               key[v] < min) {

                min =
                        key[v];

                minIndex =
                        v;
            }
        }

        return minIndex;
    }

    public void minimizeNetworkCost(
            int[][] graph) {

        int[] parent =
                new int[vertices];

        int[] key =
                new int[vertices];

        boolean[] mstSet =
                new boolean[vertices];

        Arrays.fill(
                key,
                Integer.MAX_VALUE);

        key[0] = 0;

        parent[0] = -1;

        for(int count=0;
            count<vertices-1;
            count++) {

            int u =
                    findLowestCostNode(
                            key,
                            mstSet);

            mstSet[u] = true;

            for(int v=0;
                v<vertices;
                v++) {

                if(graph[u][v] != 0
                   &&
                   !mstSet[v]
                   &&
                   graph[u][v]
                      < key[v]) {

                    parent[v] = u;

                    key[v] =
                            graph[u][v];
                }
            }
        }

        displayOptimalNetwork(
                parent,
                graph);
    }

    private void displayOptimalNetwork(
            int[] parent,
            int[][] graph) {

        int totalCost = 0;

        System.out.println(
                "\nOptimal Exchange Connectivity Network:");

        for(int i=1;
            i<vertices;
            i++) {

            System.out.println(
                    parent[i]
                    + " - "
                    + i
                    + " : "
                    + graph[i][parent[i]]);

            totalCost +=
                    graph[i][parent[i]];
        }

        System.out.println(
                "Total Connection Cost: "
                + totalCost);
    }
}
