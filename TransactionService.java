import java.util.ArrayList;

public class TransactionService {

    // Stores all transactions
    private ArrayList<Transaction> transactionList;

    // Constructor
    public TransactionService() {
        transactionList = new ArrayList<>();
    }

    // Add Transaction
    public void addTransaction(Transaction transaction) {
        transactionList.add(transaction);
        System.out.println("Transaction Recorded Successfully.");
    }

    // Display Transaction History
    public void displayTransactions() {

        if (transactionList.isEmpty()) {
            System.out.println("\nNo Transactions Found.");
            return;
        }

        System.out.println("\n========== TRANSACTION HISTORY ==========");

        for (Transaction transaction : transactionList) {
            transaction.displayTransaction();
        }
    }

    // Total Transactions
    public int getTransactionCount() {
        return transactionList.size();
    }
}