import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Market market = new Market();
        Portfolio portfolio = new Portfolio();
        User user = new User(1, "Shalini", 100000);
        TransactionService transactionService = new TransactionService();
        StockService stockService = new StockService();

        // Add Stocks
        market.addStock(new Stock(101, "TCS", 3500, 100));
        market.addStock(new Stock(102, "Infosys", 1600, 80));
        market.addStock(new Stock(103, "Reliance", 2500, 120));
        market.addStock(new Stock(104, "HDFC", 1800, 60));

        int choice;

        do {

            System.out.println("\n========== STOCK TRADING PLATFORM ==========");
            System.out.println("1. View Market");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Transaction History");
            System.out.println("6. View User Details");
            System.out.println("7. Exit");

            System.out.print("Enter Choice : ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    market.displayMarket();
                    break;

                case 2:

                    System.out.print("Enter Stock Name : ");
                    String buyStock = sc.nextLine();

                    System.out.print("Enter Quantity : ");
                    int buyQty = sc.nextInt();

                    stockService.buyStock(user, portfolio, market,
                            transactionService, buyStock, buyQty);
                    break;

                case 3:

                    sc.nextLine();

                    System.out.print("Enter Stock Name : ");
                    String sellStock = sc.nextLine();

                    System.out.print("Enter Quantity : ");
                    int sellQty = sc.nextInt();

                    stockService.sellStock(user, portfolio, market,
                            transactionService, sellStock, sellQty);
                    break;

                case 4:
                    portfolio.displayPortfolio();
                    break;

                case 5:
                    transactionService.displayTransactions();
                    break;

                case 6:
                    user.displayUser();
                    break;

                case 7:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");

            }

        } while (choice != 7);

        sc.close();
    }
}