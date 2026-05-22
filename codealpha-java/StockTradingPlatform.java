import java.util.ArrayList;
import java.util.Scanner;

// Class for Stock
class Stock {
    String stockName;
    double price;

    Stock(String stockName, double price) {
        this.stockName = stockName;
        this.price = price;
    }
}

class Transaction {
    String type;
    String stockName;
    int quantity;
    double totalAmount;

    Transaction(String type, String stockName, int quantity, double totalAmount) {
        this.type = type;
        this.stockName = stockName;
        this.quantity = quantity;
        this.totalAmount = totalAmount;
    }
}

class User {
    String userName;
    double balance;
    ArrayList<Transaction> transactions = new ArrayList<>();

    User(String userName, double balance) {
        this.userName = userName;
        this.balance = balance;
    }

    // Buy Stock
    void buyStock(Stock stock, int quantity) {
        double totalCost = stock.price * quantity;

        if (balance >= totalCost) {
            balance -= totalCost;

            transactions.add(new Transaction(
                    "BUY",
                    stock.stockName,
                    quantity,
                    totalCost));

            System.out.println("Stock Purchased Successfully!");
        } else {
            System.out.println("Insufficient Balance!");
        }
    }

    // Sell Stock
    void sellStock(Stock stock, int quantity) {
        double totalAmount = stock.price * quantity;

        balance += totalAmount;

        transactions.add(new Transaction(
                "SELL",
                stock.stockName,
                quantity,
                totalAmount));

        System.out.println("Stock Sold Successfully!");
    }

  
    void showPortfolio() {

        System.out.println("\n===== PORTFOLIO =====");
        System.out.println("User: " + userName);
        System.out.println("Available Balance: ₹" + balance);

        System.out.println("\nTransactions:");
        for (Transaction t : transactions) {
            System.out.println(
                    t.type + " | " +
                    t.stockName + " | Qty: " +
                    t.quantity + " | Amount: ₹" +
                    t.totalAmount);
        }
    }
}

public class StockTradingPlatform {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Sample Stocks
        ArrayList<Stock> market = new ArrayList<>();

        market.add(new Stock("TCS", 3500));
        market.add(new Stock("Infosys", 1450));
        market.add(new Stock("Reliance", 2800));

        // Create User
        User user = new User("Radhika", 50000);

        int choice;

        do {
            System.out.println("\n===== STOCK TRADING PLATFORM =====");
            System.out.println("1. View Market Data");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\n--- Market Data ---");

                    for (int i = 0; i < market.size(); i++) {
                        System.out.println(
                                (i + 1) + ". " +
                                market.get(i).stockName +
                                " - ₹" +
                                market.get(i).price);
                    }
                    break;

                case 2:
                    System.out.println("\nSelect Stock to Buy:");

                    for (int i = 0; i < market.size(); i++) {
                        System.out.println(
                                (i + 1) + ". " +
                                market.get(i).stockName);
                    }

                    int buyChoice = sc.nextInt();

                    System.out.print("Enter Quantity: ");
                    int buyQty = sc.nextInt();

                    user.buyStock(market.get(buyChoice - 1), buyQty);
                    break;

                case 3:
                    System.out.println("\nSelect Stock to Sell:");

                    for (int i = 0; i < market.size(); i++) {
                        System.out.println(
                                (i + 1) + ". " +
                                market.get(i).stockName);
                    }

                    int sellChoice = sc.nextInt();

                    System.out.print("Enter Quantity: ");
                    int sellQty = sc.nextInt();

                    user.sellStock(market.get(sellChoice - 1), sellQty);
                    break;

                case 4:
                    user.showPortfolio();
                    break;

                case 5:
                    System.out.println("Exiting Program...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}