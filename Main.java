package Java;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TradingPlatform platform = new TradingPlatform();

        // Add stocks
        platform.addStock(new Stock("AAPL", "Apple Inc.", 150.0));
        platform.addStock(new Stock("GOOG", "Google LLC", 2700.0));
        platform.addStock(new Stock("TSLA", "Tesla Inc.", 700.0));

        // Register user
        User user = new User("Alice", 10000.0);
        platform.registerUser(user);

        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n=== Stock Trading Menu ===");
            System.out.println("1. View Market");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            platform.updateMarket();

            switch (choice) {
                case 1:
                    platform.displayMarket();
                    break;
                case 2:
                    System.out.print("Enter stock symbol to buy: ");
                    String buySymbol = sc.next();
                    System.out.print("Enter quantity: ");
                    int buyQty = sc.nextInt();
                    if (platform.getMarket().containsKey(buySymbol)) {
                        user.buyStock(platform.getMarket().get(buySymbol), buyQty);
                    } else {
                        System.out.println("Stock not found.");
                    }
                    break;
                case 3:
                    System.out.print("Enter stock symbol to sell: ");
                    String sellSymbol = sc.next();
                    System.out.print("Enter quantity: ");
                    int sellQty = sc.nextInt();
                    if (platform.getMarket().containsKey(sellSymbol)) {
                        user.sellStock(platform.getMarket().get(sellSymbol), sellQty);
                    } else {
                        System.out.println("Stock not found.");
                    }
                    break;
                case 4:
                    user.displayPortfolio(platform.getMarket());
                    break;
                case 0:
                    System.out.println("Exiting.");
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        } while (choice != 0);

        sc.close();
    }
}
