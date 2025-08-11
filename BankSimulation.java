package BankSimulation;
import java.util.ArrayList;
import java.util.List;

class Account {
    private String accountNumber;
    private String accountHolderName;
    private double balance;
    private List<String> transactionHistory;

    // Constructor
    public Account(String accountNumber, String accountHolderName, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = initialBalance;
        this.transactionHistory = new ArrayList<>();
        transactionHistory.add("Account created with initial balance: " + initialBalance);
    }

    // Deposit Method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            transactionHistory.add("Deposited: " + amount + " | New Balance: " + balance);
            System.out.println("Successfully deposited " + amount);
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    // Withdraw Method
    public void withdraw(double amount) {
        if (amount > 0) {
            if (balance >= amount) {
                balance -= amount;
                transactionHistory.add("Withdrew: " + amount + " | New Balance: " + balance);
                System.out.println("Successfully withdrew " + amount);
            } else {
                System.out.println("Insufficient balance.");
            }
        } else {
            System.out.println("Withdrawal amount must be positive.");
        }
    }

    // Get current balance
    public double getBalance() {
        return balance;
    }

    // Print transaction history
    public void printTransactionHistory() {
        System.out.println("\nTransaction History for " + accountHolderName + ":");
        for (String record : transactionHistory) {
            System.out.println(record);
        }
    }
}

// Main Class
public class BankSimulation {
    public static void main(String[] args) {
        Account acc1 = new Account("123456789", "Mukesh Raj", 5000);

        acc1.deposit(1500);
        acc1.withdraw(2000);
        acc1.withdraw(6000); // Will show insufficient balance
        acc1.deposit(3000);

        System.out.println("\nCurrent Balance: " + acc1.getBalance());
        acc1.printTransactionHistory();
    }
}
