import java.util.ArrayList;

public class Market {

    // Stores all available stocks
    private ArrayList<Stock> stockList;

    // Constructor
    public Market() {
        stockList = new ArrayList<>();
    }

    // Add a stock
    public void addStock(Stock stock) {
        stockList.add(stock);
    }

    // Display all stocks
    public void displayMarket() {

        if (stockList.isEmpty()) {
            System.out.println("No stocks available.");
            return;
        }

        System.out.println("\n========== STOCK MARKET ==========");

        for (Stock stock : stockList) {
            stock.displayStock();
        }
    }

    // Search stock by name
    public Stock searchStock(String stockName) {

        for (Stock stock : stockList) {

            if (stock.getStockName().equalsIgnoreCase(stockName)) {
                return stock;
            }

        }

        return null;
    }

}