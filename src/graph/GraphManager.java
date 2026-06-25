package graph;

public class GraphManager {

    private MarketGraph marketGraph;

    public GraphManager() {

        marketGraph =
                new MarketGraph();
    }

    public void loadSampleData() {

        marketGraph.addSector(
                "Technology");

        marketGraph.addSector(
                "Banking");

        marketGraph.addSector(
                "Finance");

        marketGraph.addSector(
                "Energy");

        marketGraph.addSector(
                "Pharma");

        marketGraph.addRelationship(
                "Technology",
                "Banking");

        marketGraph.addRelationship(
                "Technology",
                "Finance");

        marketGraph.addRelationship(
                "Finance",
                "Energy");

        marketGraph.addRelationship(
                "Banking",
                "Pharma");
    }

    public MarketGraph
    getMarketGraph(){

        return marketGraph;
    }
}