package main;

import java.util.Scanner;

public class ExchangeOptimizationMenu {

    private Scanner scanner =
            new Scanner(System.in);

    public int showMenu() {

        System.out.println(
                "\n===== EXCHANGE OPTIMIZATION =====");

        System.out.println(
                "1. Dijkstra Algorithm");

        System.out.println(
                "2. Bellman Ford Algorithm");

        System.out.println(
                "3. Floyd Warshall Algorithm");

        System.out.println(
                "4. Topological Sort");

        System.out.println(
                "0. Back");

        System.out.print(
                "Enter Choice: ");

        return scanner.nextInt();
    }
}