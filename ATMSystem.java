import java.time.LocalDate;
import java.util.Scanner;

public class ATMSystem {
    public static void main(String[] args) {
        ATM atm = new ATM("ATM001", 50000.0);

        Account account1 = new Account("ACC123456", "John Doe", 5000.0, "1234");
        Account account2 = new Account("ACC789012", "Jane Smith", 10000.0, "5678");

        ATMCard card1 = new ATMCard("4567123456789012", "ACC123456", LocalDate.of(2025, 12, 31));
        ATMCard card2 = new ATMCard("4567987654321098", "ACC789012", LocalDate.of(2026, 6, 30));

        atm.addAccount(account1, card1);
        atm.addAccount(account2, card2);

        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Welcome to ATM System ===");
        System.out.print("Enter your card number: ");
        String cardNumber = scanner.nextLine();

        if (!atm.insertCard(cardNumber)) {
            System.out.println("Transaction failed. Please try again.");
            scanner.close();
            return;
        }

        System.out.print("Enter your PIN: ");
        String pin = scanner.nextLine();

        if (!atm.validatePin(cardNumber, pin)) {
            System.out.println("Invalid PIN. Transaction failed.");
            scanner.close();
            return;
        }

        System.out.println("PIN verified successfully!");

        while (true) {
            System.out.println("\n=== ATM Menu ===");
            System.out.println("1. Check Balance");
            System.out.println("2. Withdraw Cash");
            System.out.println("3. Deposit Cash");
            System.out.println("4. Change PIN");
            System.out.println("5. Transaction History");
            System.out.println("6. Exit");
            System.out.print("Select an option: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    double balance = atm.checkBalance(cardNumber);
                    System.out.printf("Your current balance is: $%.2f%n", balance);
                    break;

                case 2:
                    System.out.print("Enter withdrawal amount: $");
                    double withdrawAmount = scanner.nextDouble();
                    atm.withdraw(cardNumber, withdrawAmount);
                    break;

                case 3:
                    System.out.print("Enter deposit amount: $");
                    double depositAmount = scanner.nextDouble();
                    atm.deposit(cardNumber, depositAmount);
                    break;

                case 4:
                    scanner.nextLine();
                    System.out.print("Enter current PIN: ");
                    String currentPin = scanner.nextLine();
                    System.out.print("Enter new PIN: ");
                    String newPin = scanner.nextLine();
                    atm.changePin(cardNumber, currentPin, newPin);
                    break;

                case 5:
                    atm.printTransactionHistory(cardNumber);
                    break;

                case 6:
                    System.out.println("Thank you for using our ATM. Have a great day!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
}