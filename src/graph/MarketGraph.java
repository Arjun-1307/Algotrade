package graph;

import java.util.*;

public class MarketGraph {

    private Map<String, List<String>> graph;

    public MarketGraph() {

        graph = new HashMap<>();
    }

    public void addSector(String sector) {

        graph.putIfAbsent(
                sector,
                new ArrayList<>());
    }

    public void addRelationship(
            String sector1,
            String sector2) {

        graph.get(sector1).add(sector2);
        graph.get(sector2).add(sector1);
    }

    public void displayGraph() {

        for(String sector :
                graph.keySet()) {

            System.out.println(
                    sector + " -> "
                    + graph.get(sector));
        }
    }

    public Map<String,List<String>>
    getGraph() {

        return graph;
    }
    
    public void traverseBroadly(String start){

        Set<String> visited =
                new HashSet<>();

        Queue<String> queue =
                new LinkedList<>();

        visited.add(start);
        queue.add(start);

        while(!queue.isEmpty()){

            String current =
                    queue.poll();

            System.out.print(
                    current + " ");

            for(String neighbor :
                    graph.get(current)){

                if(!visited.contains(neighbor)){

                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
    }
    
    public void traverseDeeply(String start){

        Set<String> visited =
                new HashSet<>();

        traverseDeeplyRecursively(start,visited);
    }

    private void traverseDeeplyRecursively(
            String current,
            Set<String> visited){

        visited.add(current);

        System.out.print(
                current + " ");

        for(String neighbor :
                graph.get(current)){

            if(!visited.contains(neighbor))
                traverseDeeplyRecursively(
                        neighbor,
                        visited);
        }
    }
}

