package main;

import java.util.Scanner;

public class PortfolioOptimizationMenu {

    private Scanner scanner =
            new Scanner(System.in);

    public int showMenu() {

        System.out.println(
                "\n===== PORTFOLIO OPTIMIZATION =====");

        System.out.println(
                "1. Activity Selection");

        System.out.println(
                "2. Fractional Knapsack");

        System.out.println(
                "3. 0/1 Knapsack");

        System.out.println(
                "4. Longest Increasing Subsequence");

        System.out.println(
                "0. Back");

        System.out.print(
                "Enter Choice: ");

        return scanner.nextInt();
    }
}