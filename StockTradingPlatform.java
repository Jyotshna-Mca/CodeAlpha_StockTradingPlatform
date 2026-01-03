import java.util.*;
import java.io.*;

class Stock {
    String symbol;
    double price;

    Stock(String symbol, double price) {
        this.symbol = symbol;
        this.price = price;
    }
}

class Transaction {
    String type;
    String symbol;
    int quantity;
    double price;
    Date date;

    Transaction(String type, String symbol, int quantity, double price) {
        this.type = type;
        this.symbol = symbol;
        this.quantity = quantity;
        this.price = price;
        this.date = new Date();
    }

    @Override
    public String toString() {
        return date + " | " + type + " | " + symbol +
                " | Qty: " + quantity + " | Price: " + price;
    }
}

class User {
    String name;
    double balance;
    Map<String, Integer> portfolio = new HashMap<>();
    List<Transaction> transactions = new ArrayList<>();

    User(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }
}

public class StockTradingPlatform {

    static Scanner sc = new Scanner(System.in);
    static List<Stock> market = new ArrayList<>();
    static User user;

    public static void main(String[] args) {

        market.add(new Stock("AAPL", 150));
        market.add(new Stock("GOOG", 2800));
        market.add(new Stock("TSLA", 700));

        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        user = new User(name, 10000);

        int choice;
        do {
            System.out.println("\n===== STOCK TRADING PLATFORM =====");
            System.out.println("1. View Market Data");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Save Portfolio to File");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> showMarket();
                case 2 -> buyStock();
                case 3 -> sellStock();
                case 4 -> viewPortfolio();
                case 5 -> saveToFile();
                case 0 -> {
                    saveToFile();
                    System.out.println("Thank you for trading!");
                }
                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }

    static void showMarket() {
        System.out.println("\n--- Market Data ---");
        for (Stock s : market) {
            System.out.println(s.symbol + " : $" + s.price);
        }
    }

    static void buyStock() {
        System.out.print("Enter stock symbol: ");
        String symbol = sc.next();
        System.out.print("Enter quantity: ");
        int qty = sc.nextInt();

        for (Stock s : market) {
            if (s.symbol.equalsIgnoreCase(symbol)) {
                double cost = s.price * qty;
                if (cost <= user.balance) {
                    user.balance -= cost;
                    user.portfolio.put(symbol,
                            user.portfolio.getOrDefault(symbol, 0) + qty);
                    user.transactions.add(
                            new Transaction("BUY", symbol, qty, s.price));
                    System.out.println("Stock purchased successfully!");
                } else {
                    System.out.println("Insufficient balance!");
                }
                return;
            }
        }
        System.out.println("Stock not found!");
    }

    static void sellStock() {
        System.out.print("Enter stock symbol: ");
        String symbol = sc.next();
        System.out.print("Enter quantity: ");
        int qty = sc.nextInt();

        if (!user.portfolio.containsKey(symbol) ||
                user.portfolio.get(symbol) < qty) {
            System.out.println("Not enough stock to sell!");
            return;
        }

        for (Stock s : market) {
            if (s.symbol.equalsIgnoreCase(symbol)) {
                user.balance += s.price * qty;
                user.portfolio.put(symbol,
                        user.portfolio.get(symbol) - qty);
                user.transactions.add(
                        new Transaction("SELL", symbol, qty, s.price));
                System.out.println("Stock sold successfully!");
                return;
            }
        }
    }

    static void viewPortfolio() {
        System.out.println("\n--- Portfolio ---");
        System.out.println("Balance: $" + user.balance);
        for (String key : user.portfolio.keySet()) {
            System.out.println(key + " : " + user.portfolio.get(key));
        }

        System.out.println("\n--- Transactions ---");
        for (Transaction t : user.transactions) {
            System.out.println(t);
        }
    }

    static void saveToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter("portfolio.txt"))) {
            pw.println("User: " + user.name);
            pw.println("Balance: " + user.balance);
            pw.println("\nPortfolio:");
            for (String key : user.portfolio.keySet()) {
                pw.println(key + " : " + user.portfolio.get(key));
            }
            pw.println("\nTransactions:");
            for (Transaction t : user.transactions) {
                pw.println(t);
            }
            System.out.println("Portfolio saved to portfolio.txt");
        } catch (IOException e) {
            System.out.println("Error saving file");
        }
    }
}
