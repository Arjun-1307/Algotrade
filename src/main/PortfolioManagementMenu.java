package main;

import java.util.Scanner;

public class PortfolioManagementMenu {

    private Scanner scanner =
            new Scanner(System.in);

    public int showMenu() {

        System.out.println(
                "\n===== PORTFOLIO MANAGEMENT =====");

        System.out.println(
                "1. View Portfolio");

        System.out.println(
                "2. Buy Stock");

        System.out.println(
                "3. Sell Stock");

        System.out.println(
                "0. Back");

        System.out.print(
                "Enter Choice: ");

        return scanner.nextInt();
    }
}