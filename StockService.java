public class StockService {

    // Buy Stock
    public void buyStock(User user, Portfolio portfolio, Market market,
                         TransactionService transactionService,
                         String stockName, int quantity) {

        // Search Stock
        Stock stock = market.searchStock(stockName);

        if (stock == null) {
            System.out.println("Stock not found.");
            return;
        }

        // Check Availability
        if (quantity > stock.getAvailableQuantity()) {
            System.out.println("Not enough shares available.");
            return;
        }

        // Calculate Total Price
        double totalPrice = stock.getPrice() * quantity;

        // Check User Balance
        if (user.getBalance() < totalPrice) {
            System.out.println("Insufficient Balance.");
            return;
        }

        // Deduct Balance
        user.withdraw(totalPrice);

        // Add Stock to Portfolio
        portfolio.buyStock(stockName, quantity);

        // Update Market Quantity
        stock.setAvailableQuantity(stock.getAvailableQuantity() - quantity);

        // Save Transaction
        Transaction transaction = new Transaction(
                transactionService.getTransactionCount() + 1,
                stockName,
                quantity,
                stock.getPrice(),
                "BUY");

        transactionService.addTransaction(transaction);

        System.out.println("Stock Purchased Successfully.");
    }

    // Sell Stock
    public void sellStock(User user, Portfolio portfolio, Market market,
                          TransactionService transactionService,
                          String stockName, int quantity) {

        // Search Stock
        Stock stock = market.searchStock(stockName);

        if (stock == null) {
            System.out.println("Stock not found.");
            return;
        }

        // Try Selling from Portfolio
        boolean sold = portfolio.sellStock(stockName, quantity);

        if (!sold) {
            return;
        }

        // Calculate Amount
        double amount = stock.getPrice() * quantity;

        // Deposit Money
        user.deposit(amount);

        // Increase Market Quantity
        stock.setAvailableQuantity(stock.getAvailableQuantity() + quantity);

        // Save Transaction
        Transaction transaction = new Transaction(
                transactionService.getTransactionCount() + 1,
                stockName,
                quantity,
                stock.getPrice(),
                "SELL");

        transactionService.addTransaction(transaction);

        System.out.println("Stock Sold Successfully.");
    }
}