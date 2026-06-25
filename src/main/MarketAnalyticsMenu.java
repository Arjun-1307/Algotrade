package main;

import java.util.Scanner;

public class MarketAnalyticsMenu {

    private Scanner scanner =
            new Scanner(System.in);

    public int showMenu() {

        System.out.println(
                "\n===== MARKET ANALYTICS =====");

        System.out.println(
                "1. Segment Tree Analysis");

        System.out.println(
                "2. Fenwick Tree Analysis");

        System.out.println(
                "3. B-Tree Records");

        System.out.println(
                "4. B+ Tree Range Query");

        System.out.println(
                "0. Back");

        System.out.print(
                "Enter Choice: ");

        return scanner.nextInt();
    }
}