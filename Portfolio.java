import java.util.HashMap;
import java.util.Map;

public class Portfolio {

    private HashMap<String, Integer> stocks;

    public Portfolio() {
        stocks = new HashMap<>();
    }

    // Buy Stock
    public void buyStock(String stockName, int quantity) {

        if (stocks.containsKey(stockName)) {
            stocks.put(stockName, stocks.get(stockName) + quantity);
        } else {
            stocks.put(stockName, quantity);
        }

        System.out.println(quantity + " shares of " + stockName + " added to portfolio.");
    }

    // Sell Stock
    public boolean sellStock(String stockName, int quantity) {

        if (!stocks.containsKey(stockName)) {
            System.out.println("You don't own this stock.");
            return false;
        }

        int currentQuantity = stocks.get(stockName);

        if (quantity > currentQuantity) {
            System.out.println("Not enough shares to sell.");
            return false;
        }

        if (quantity == currentQuantity) {
            stocks.remove(stockName);
        } else {
            stocks.put(stockName, currentQuantity - quantity);
        }

        System.out.println(quantity + " shares of " + stockName + " sold.");
        return true;
    }

    // Display Portfolio
    public void displayPortfolio() {

        if (stocks.isEmpty()) {
            System.out.println("\nPortfolio is Empty.");
            return;
        }

        System.out.println("\n========== YOUR PORTFOLIO ==========");

        for (Map.Entry<String, Integer> entry : stocks.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue() + " shares");
        }
    }
}