public class Transaction {

    // Instance Variables
    private int transactionId;
    private String stockName;
    private int quantity;
    private double price;
    private String type;   // BUY or SELL

    // Default Constructor
    public Transaction() {

    }

    // Parameterized Constructor
    public Transaction(int transactionId, String stockName, int quantity, double price, String type) {
        this.transactionId = transactionId;
        this.stockName = stockName;
        this.quantity = quantity;
        this.price = price;
        this.type = type;
    }

    // Getters
    public int getTransactionId() {
        return transactionId;
    }

    public String getStockName() {
        return stockName;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    public String getType() {
        return type;
    }

    // Setters
    public void setTransactionId(int transactionId) {
        this.transactionId = transactionId;
    }

    public void setStockName(String stockName) {
        this.stockName = stockName;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setType(String type) {
        this.type = type;
    }

    // Display Transaction
    public void displayTransaction() {

        System.out.println("-----------------------------------");
        System.out.println("Transaction ID : " + transactionId);
        System.out.println("Type           : " + type);
        System.out.println("Stock Name     : " + stockName);
        System.out.println("Quantity       : " + quantity);
        System.out.println("Price          : Rs. " + price);
        System.out.println("-----------------------------------");

    }

}