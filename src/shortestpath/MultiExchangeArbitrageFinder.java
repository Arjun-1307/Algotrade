package shortestpath;

public class MultiExchangeArbitrageFinder {

	public static final int INF = 99999;

    public void findAllPairsArbitrage(
            int[][] graph) {

        int vertices =
                graph.length;

        int[][] distance =
                new int[vertices][vertices];

        for(int i=0;i<vertices;i++) {

            for(int j=0;j<vertices;j++) {

                distance[i][j]
                        =
                        graph[i][j];
            }
        }

        for(int k=0;k<vertices;k++) {

            for(int i=0;i<vertices;i++) {

                for(int j=0;j<vertices;j++) {

                    if(distance[i][k]
                       +
                       distance[k][j]

                       <

                       distance[i][j]) {

                        distance[i][j]
                                =
                                distance[i][k]
                                +
                                distance[k][j];
                    }
                }
            }
        }

        displayArbitrageRates(distance);
    }

    private void displayArbitrageRates(
            int[][] distance) {

        System.out.println(
                "All Pairs Arbitrage Rates");

        for(int[] row
                : distance) {

            for(int value
                    : row) {

                System.out.print(
                        value + " ");
            }

            System.out.println();
        }
    }
}
