public class Stock {

    // Instance Variables
    private int stockId;
    private String stockName;
    private double price;
    private int availableQuantity;

    // Default Constructor
    public Stock() {

    }

    // Parameterized Constructor
    public Stock(int stockId, String stockName, double price, int availableQuantity) {
        this.stockId = stockId;
        this.stockName = stockName;
        this.price = price;
        this.availableQuantity = availableQuantity;
    }

    // Getter Methods
    public int getStockId() {
        return stockId;
    }

    public String getStockName() {
        return stockName;
    }

    public double getPrice() {
        return price;
    }

    public int getAvailableQuantity() {
        return availableQuantity;
    }

    // Setter Methods
    public void setStockId(int stockId) {
        this.stockId = stockId;
    }

    public void setStockName(String stockName) {
        this.stockName = stockName;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setAvailableQuantity(int availableQuantity) {
        this.availableQuantity = availableQuantity;
    }

    // Display Stock Details
    public void displayStock() {
        System.out.println("-----------------------------------");
        System.out.println("Stock ID           : " + stockId);
        System.out.println("Stock Name         : " + stockName);
        System.out.println("Price              : Rs. " + price);
        System.out.println("Available Quantity : " + availableQuantity);
        System.out.println("-----------------------------------");
    }
}