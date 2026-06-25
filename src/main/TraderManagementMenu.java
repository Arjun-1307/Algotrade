package main;

import java.util.Scanner;

public class TraderManagementMenu {

    private Scanner scanner =
            new Scanner(System.in);

    public int showMenu() {

        System.out.println(
                "\n===== TRADER MANAGEMENT =====");

        System.out.println(
                "1. Add Trader");

        System.out.println(
                "2. Search Trader");

        System.out.println(
                "3. Display Traders");

        System.out.println(
                "0. Back");

        System.out.print(
                "Enter Choice: ");

        return scanner.nextInt();
    }
}