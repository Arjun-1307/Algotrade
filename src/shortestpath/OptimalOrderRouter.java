package shortestpath;

import java.util.*;

public class OptimalOrderRouter {

    private int vertices;
    private int[][] graph;

    public OptimalOrderRouter(int vertices) {

        this.vertices = vertices;
        graph = new int[vertices][vertices];
    }

    public void addEdge(
            int source,
            int destination,
            int weight) {

        graph[source][destination] = weight;
    }

    public void calculateOptimalRoute(int source) {

        int[] distance =
                new int[vertices];

        boolean[] visited =
                new boolean[vertices];

        Arrays.fill(
                distance,
                Integer.MAX_VALUE);

        distance[source] = 0;

        for(int count=0;
            count<vertices-1;
            count++) {

            int u =
                    findLowestCostExchange(
                            distance,
                            visited);

            visited[u] = true;

            for(int v=0;
                v<vertices;
                v++) {

                if(!visited[v]
                   && graph[u][v] != 0
                   && distance[u]
                      != Integer.MAX_VALUE

                   && distance[u]
                      + graph[u][v]
                      < distance[v]) {

                    distance[v]
                            =
                            distance[u]
                            +
                            graph[u][v];
                }
            }
        }

        displayOptimalRoutes(distance);
    }

    private int findLowestCostExchange(
            int[] distance,
            boolean[] visited) {

        int min =
                Integer.MAX_VALUE;

        int index = -1;

        for(int i=0;
            i<vertices;
            i++) {

            if(!visited[i]
               &&
               distance[i] <= min) {

                min = distance[i];
                index = i;
            }
        }

        return index;
    }

    private void displayOptimalRoutes(
            int[] distance) {

        System.out.println(
                "\nOptimal Routes:");

        for(int i=0;
            i<vertices;
            i++) {

            System.out.println(
                    i + " -> "
                    + distance[i]);
        }
    }
}
