package shortestpath;

import java.util.*;

public class OrderExecutionPlanner {

    private int vertices;

    private List<Integer>[] graph;

    public OrderExecutionPlanner(
            int vertices) {

        this.vertices = vertices;

        graph =
                new ArrayList[vertices];

        for(int i=0;
            i<vertices;
            i++) {

            graph[i]
                    =
                    new ArrayList<>();
        }
    }

    public void addEdge(
            int source,
            int destination) {

        graph[source]
                .add(destination);
    }

    public void planExecutionSequence() {

        int[] indegree =
                new int[vertices];

        for(int i=0;
            i<vertices;
            i++) {

            for(int node
                    : graph[i]) {

                indegree[node]++;
            }
        }

        Queue<Integer> queue =
                new LinkedList<>();

        for(int i=0;
            i<vertices;
            i++) {

            if(indegree[i] == 0)
                queue.add(i);
        }

        while(!queue.isEmpty()) {

            int current =
                    queue.poll();

            System.out.print(
                    current + " ");

            for(int node
                    : graph[current]) {

                indegree[node]--;

                if(indegree[node] == 0)
                    queue.add(node);
            }
        }
    }
}
