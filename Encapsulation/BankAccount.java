package Encapsulation;

public class BankAccount {
    // Private variables (data hiding)
    private String accountNumber;
    private double balance;

    // Constructor
    public BankAccount(String accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }

    // Getter for accountNumber
    public String getAccountNumber() {
        return accountNumber;
    }

    // Getter for balance
    public double getBalance() {
        return balance;
    }

    // Deposit method (controlled access)
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    // Withdraw method (controlled access)
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance or invalid amount!");
        }
    }
}

class Main {
    public static void main(String[] args) {
        // Create a bank account object
        BankAccount account = new BankAccount("ACC123", 1000);

        // Accessing data using methods (encapsulation)
        System.out.println("Account Number: " + account.getAccountNumber());
        System.out.println("Balance: " + account.getBalance());

        // Deposit and withdraw using controlled methods
        account.deposit(500);    // Balance becomes 1500
        account.withdraw(200);   // Balance becomes 1300
        System.out.println("Balance after transactions: " + account.getBalance());
    }
}
