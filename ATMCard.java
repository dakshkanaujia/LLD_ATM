import java.time.LocalDate;

public class ATMCard {
    private String cardNumber;
    private String accountNumber;
    private LocalDate expiryDate;
    private boolean isBlocked;

    public ATMCard(String cardNumber, String accountNumber, LocalDate expiryDate) {
        this.cardNumber = cardNumber;
        this.accountNumber = accountNumber;
        this.expiryDate = expiryDate;
        this.isBlocked = false;
    }

    public boolean isValid() {
        return !isBlocked && !isExpired();
    }

    public boolean isExpired() {
        return LocalDate.now().isAfter(expiryDate);
    }

    public void blockCard() {
        this.isBlocked = true;
    }

    public void unblockCard() {
        this.isBlocked = false;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public boolean isBlocked() {
        return isBlocked;
    }
}