import java.time.LocalDateTime;

public class Transaction {
    private String transactionId;
    private TransactionType type;
    private double amount;
    private LocalDateTime timestamp;
    private String accountNumber;
    private double balanceAfterTransaction;

    public enum TransactionType {
        DEPOSIT,
        WITHDRAWAL,
        BALANCE_INQUIRY,
        PIN_CHANGE
    }

    public Transaction(String transactionId, TransactionType type, double amount,
                      String accountNumber, double balanceAfterTransaction) {
        this.transactionId = transactionId;
        this.type = type;
        this.amount = amount;
        this.accountNumber = accountNumber;
        this.balanceAfterTransaction = balanceAfterTransaction;
        this.timestamp = LocalDateTime.now();
    }

    public String getTransactionId() {
        return transactionId;
    }

    public TransactionType getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalanceAfterTransaction() {
        return balanceAfterTransaction;
    }

    @Override
    public String toString() {
        return String.format("Transaction ID: %s | Type: %s | Amount: %.2f | Balance: %.2f | Time: %s",
                transactionId, type, amount, balanceAfterTransaction, timestamp);
    }
}