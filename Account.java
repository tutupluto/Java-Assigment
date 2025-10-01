import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Account extends Bank {

    public Account(String accountName, double balance) {
        super(accountName, balance);
    }

    @Override
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive.");
            return;
        }
        balance += amount;
        logTransaction("Deposited: $" + amount);
    }

    @Override
    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient funds.");
            return;
        }
        balance -= amount;
        logTransaction("Withdrew: $" + amount);
    }

    @Override
    public double getBalance() {
        return balance;
    }

    private void logTransaction(String message) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("Bank.txt", true))) {
            writer.write(accountName + " - " + message + " | Balance: $" + balance);
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
}
