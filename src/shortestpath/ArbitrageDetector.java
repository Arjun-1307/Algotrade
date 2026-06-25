package shortestpath;

import java.util.*;

public class ArbitrageDetector {

    static class Edge {

        int source;
        int destination;
        int weight;

        Edge(
                int source,
                int destination,
                int weight) {

            this.source = source;
            this.destination = destination;
            this.weight = weight;
        }
    }

    private int vertices;
    private List<Edge> edges;

    public ArbitrageDetector(
            int vertices) {

        this.vertices = vertices;
        edges =
                new ArrayList<>();
    }

    public void addEdge(
            int source,
            int destination,
            int weight) {

        edges.add(
                new Edge(
                        source,
                        destination,
                        weight));
    }

    public void detectArbitrageOpportunities(
            int source) {

        int[] distance =
                new int[vertices];

        Arrays.fill(
                distance,
                Integer.MAX_VALUE);

        distance[source] = 0;

        for(int i=1;
            i<vertices;
            i++) {

            for(Edge edge
                    : edges) {

                if(distance[
                        edge.source]
                   != Integer.MAX_VALUE

                   &&
                   distance[
                        edge.source]
                   +
                   edge.weight

                   <
                   distance[
                        edge.destination]) {

                    distance[
                            edge.destination]
                            =
                            distance[
                            edge.source]
                            +
                            edge.weight;
                }
            }
        }

        for(Edge edge
                : edges) {

            if(distance[
                    edge.source]
                    != Integer.MAX_VALUE

                    &&

                    distance[
                    edge.source]
                    +
                    edge.weight

                    <

                    distance[
                    edge.destination]) {

                System.out.println(
                        "Arbitrage Opportunity Detected");

                return;
            }
        }

        System.out.println(
                "No Arbitrage Found");
    }
}
