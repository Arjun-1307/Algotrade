package main;

import java.util.Scanner;


public class StockManagementMenu {

    private Scanner scanner =
            new Scanner(System.in);

    public int showMenu() {

        System.out.println(
                "\n===== STOCK MANAGEMENT =====");

        System.out.println(
                "1 Add Stock");

        System.out.println(
                "2 Search Stock");

        System.out.println(
                "3 Display Stocks");

        System.out.println(
                "4 Delete Stock");

        System.out.println(
                "0 Back");

        System.out.print(
                "Enter Choice: ");

        return scanner.nextInt();
    }
}