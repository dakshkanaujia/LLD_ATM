import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class ATM {
    private String atmId;
    private double cashAvailable;
    private Map<String, Account> accounts;
    private Map<String, ATMCard> cards;
    private int maxWithdrawalLimit;
    private int failedAttempts;
    private static final int MAX_FAILED_ATTEMPTS = 3;

    public ATM(String atmId, double initialCash) {
        this.atmId = atmId;
        this.cashAvailable = initialCash;
        this.accounts = new HashMap<>();
        this.cards = new HashMap<>();
        this.maxWithdrawalLimit = 10000;
        this.failedAttempts = 0;
    }

    public void addAccount(Account account, ATMCard card) {
        accounts.put(account.getAccountNumber(), account);
        cards.put(card.getCardNumber(), card);
    }

    public boolean insertCard(String cardNumber) {
        ATMCard card = cards.get(cardNumber);
        if (card == null) {
            System.out.println("Invalid card number");
            return false;
        }
        if (!card.isValid()) {
            System.out.println("Card is blocked or expired");
            return false;
        }
        return true;
    }

    public boolean validatePin(String cardNumber, String pin) {
        ATMCard card = cards.get(cardNumber);
        if (card == null) return false;

        Account account = accounts.get(card.getAccountNumber());
        if (account == null) return false;

        if (account.validatePin(pin)) {
            failedAttempts = 0;
            return true;
        } else {
            failedAttempts++;
            if (failedAttempts >= MAX_FAILED_ATTEMPTS) {
                card.blockCard();
                System.out.println("Card blocked due to multiple failed attempts");
            }
            return false;
        }
    }

    public double checkBalance(String cardNumber) {
        ATMCard card = cards.get(cardNumber);
        if (card == null) return -1;

        Account account = accounts.get(card.getAccountNumber());
        if (account == null) return -1;

        Transaction transaction = new Transaction(
            generateTransactionId(),
            Transaction.TransactionType.BALANCE_INQUIRY,
            0,
            account.getAccountNumber(),
            account.getBalance()
        );
        account.addTransaction(transaction);

        return account.getBalance();
    }

    public boolean withdraw(String cardNumber, double amount) {
        if (amount > maxWithdrawalLimit) {
            System.out.println("Amount exceeds withdrawal limit");
            return false;
        }

        if (amount > cashAvailable) {
            System.out.println("Insufficient cash in ATM");
            return false;
        }

        ATMCard card = cards.get(cardNumber);
        if (card == null) return false;

        Account account = accounts.get(card.getAccountNumber());
        if (account == null) return false;

        if (account.withdraw(amount)) {
            cashAvailable -= amount;
            Transaction transaction = new Transaction(
                generateTransactionId(),
                Transaction.TransactionType.WITHDRAWAL,
                amount,
                account.getAccountNumber(),
                account.getBalance()
            );
            account.addTransaction(transaction);
            System.out.println("Withdrawal successful. Please collect your cash.");
            return true;
        } else {
            System.out.println("Insufficient funds in account");
            return false;
        }
    }

    public boolean deposit(String cardNumber, double amount) {
        if (amount <= 0) {
            System.out.println("Invalid deposit amount");
            return false;
        }

        ATMCard card = cards.get(cardNumber);
        if (card == null) return false;

        Account account = accounts.get(card.getAccountNumber());
        if (account == null) return false;

        account.deposit(amount);
        cashAvailable += amount;

        Transaction transaction = new Transaction(
            generateTransactionId(),
            Transaction.TransactionType.DEPOSIT,
            amount,
            account.getAccountNumber(),
            account.getBalance()
        );
        account.addTransaction(transaction);
        System.out.println("Deposit successful");
        return true;
    }

    public boolean changePin(String cardNumber, String oldPin, String newPin) {
        if (!validatePin(cardNumber, oldPin)) {
            System.out.println("Invalid current PIN");
            return false;
        }

        ATMCard card = cards.get(cardNumber);
        Account account = accounts.get(card.getAccountNumber());

        account.changePin(newPin);

        Transaction transaction = new Transaction(
            generateTransactionId(),
            Transaction.TransactionType.PIN_CHANGE,
            0,
            account.getAccountNumber(),
            account.getBalance()
        );
        account.addTransaction(transaction);
        System.out.println("PIN changed successfully");
        return true;
    }

    public void printTransactionHistory(String cardNumber) {
        ATMCard card = cards.get(cardNumber);
        if (card == null) return;

        Account account = accounts.get(card.getAccountNumber());
        if (account == null) return;

        System.out.println("\n=== Transaction History ===");
        for (Transaction transaction : account.getTransactionHistory()) {
            System.out.println(transaction);
        }
    }

    private String generateTransactionId() {
        return "TXN" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    public double getCashAvailable() {
        return cashAvailable;
    }

    public String getAtmId() {
        return atmId;
    }
}