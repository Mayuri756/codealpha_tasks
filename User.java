package Java;
import java.util.HashMap;
import java.util.Map;

public class User {
    private String name;
    private double balance;
    private Map<String, Integer> portfolio;

    public User(String name, double balance) {
        this.name = name;
        this.balance = balance;
        this.portfolio = new HashMap<>();
    }

    public void buyStock(Stock stock, int quantity) {
        double totalCost = stock.getPrice() * quantity;
        if (balance >= totalCost) {
            balance -= totalCost;
            portfolio.put(stock.getSymbol(), portfolio.getOrDefault(stock.getSymbol(), 0) + quantity);
            System.out.println("Bought " + quantity + " shares of " + stock.getSymbol());
        } else {
            System.out.println("Insufficient balance.");
        }
    }

    public void sellStock(Stock stock, int quantity) {
        int currentQuantity = portfolio.getOrDefault(stock.getSymbol(), 0);
        if (currentQuantity >= quantity) {
            balance += stock.getPrice() * quantity;
            portfolio.put(stock.getSymbol(), currentQuantity - quantity);
            System.out.println("Sold " + quantity + " shares of " + stock.getSymbol());
        } else {
            System.out.println("Not enough shares to sell.");
        }
    }

    public void displayPortfolio(Map<String, Stock> market) {
        System.out.println("Portfolio of " + name + ":");
        double totalValue = 0;
        for (String symbol : portfolio.keySet()) {
            int qty = portfolio.get(symbol);
            double price = market.get(symbol).getPrice();
            totalValue += qty * price;
            System.out.println(symbol + ": " + qty + " shares @ $" + price);
        }
        System.out.println("Total Portfolio Value: $" + totalValue);
        System.out.println("Available Balance: $" + balance);
    }
}

