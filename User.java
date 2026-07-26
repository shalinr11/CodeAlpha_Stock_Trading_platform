public class User {

    // Instance Variables
    private int userId;
    private String userName;
    private double balance;

    // Default Constructor
    public User() {

    }

    // Parameterized Constructor
    public User(int userId, String userName, double balance) {
        this.userId = userId;
        this.userName = userName;
        this.balance = balance;
    }

    // Getters
    public int getUserId() {
        return userId;
    }

    public String getUserName() {
        return userName;
    }

    public double getBalance() {
        return balance;
    }

    // Setters
    public void setUserId(int userId) {
        this.userId = userId;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    // Deposit Money
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Rs. " + amount + " deposited successfully.");
    }

    // Withdraw Money
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Rs. " + amount + " withdrawn successfully.");
        } else {
            System.out.println("Insufficient Balance!");
        }
    }

    // Display User Details
    public void displayUser() {
        System.out.println("-----------------------------------");
        System.out.println("User ID   : " + userId);
        System.out.println("User Name : " + userName);
        System.out.println("Balance   : Rs. " + balance);
        System.out.println("-----------------------------------");
    }
}