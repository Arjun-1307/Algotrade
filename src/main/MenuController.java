package main;

import java.util.Scanner;

public class MenuController {

    private Scanner scanner;

    public MenuController() {
        scanner = new Scanner(System.in);
    }

    public int showMenu() {

        System.out.println("\n============================");
        System.out.println("         ALGOTRADE");
        System.out.println("============================");

        System.out.println("1. Stock Management");
        System.out.println("2. Trader Management");
        System.out.println("3. Portfolio Management");

        System.out.println("4. Stock Ranking Engine");
        System.out.println("5. Market Analytics");

        System.out.println("6. Market Network Analysis");
        System.out.println("7. Exchange Optimization");

        System.out.println("8. Portfolio Optimization");

        System.out.println("9. Buy Order");
        System.out.println("10. Sell Order");
        System.out.println("11. Match Orders");

        System.out.println("12. Transaction History");

        System.out.println("13. Generate Reports");
        System.out.println("14. Dashboard");

        System.out.println("15. Performance Analysis");
        System.out.println("16. DSA Coverage");

        System.out.println("0. Exit");

        System.out.print("\nEnter Choice: ");

        return scanner.nextInt();
    }
}