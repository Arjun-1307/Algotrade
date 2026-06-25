package main;

import java.util.Scanner;

public class MarketNetworkMenu {

    private Scanner scanner =
            new Scanner(System.in);

    public int showMenu() {

        System.out.println(
                "\n===== MARKET NETWORK =====");

        System.out.println(
                "1. Broad Network Exploration");

        System.out.println(
                "2. Deep Network Exploration");

        System.out.println(
                "3. Exchange Connectivity Plan");

        System.out.println(
                "0. Back");

        System.out.print(
                "Enter Choice: ");

        return scanner.nextInt();
    }
}