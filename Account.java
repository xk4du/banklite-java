import java.util.ArrayList;

public class Account {
    private int accountNumber;
    private String fullName;
    private String birthDate;
    private String identityNumber;
    private String email;
    private String phone;
    private String address;
    private String accountType;
    private double balance;
    private ArrayList<String> transactionHistory;

    public Account(int accountNumber, String fullName, String birthDate, String identityNumber,
                   String email, String phone, String address, String accountType) {
        this.accountNumber = accountNumber;
        this.fullName = fullName;
        this.birthDate = birthDate;
        this.identityNumber = identityNumber;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.accountType = accountType;
        this.balance = 0.0;
        this.transactionHistory = new ArrayList<>();
        this.transactionHistory.add("Account created with initial balance: $0.00");
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getIdentityNumber() {
        return identityNumber;
    }

    public String getFullName() {
        return fullName;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
        transactionHistory.add("Deposit: +$" + String.format("%.2f", amount));
    }

    public boolean withdraw(double amount) {
        if (amount > balance) {
            return false;
        }

        balance -= amount;
        transactionHistory.add("Withdraw: -$" + String.format("%.2f", amount));
        return true;
    }

    public void updateContact(String email, String phone, String address) {
        this.email = email;
        this.phone = phone;
        this.address = address;
        transactionHistory.add("Contact information updated.");
    }

    public void showAccountSummary() {
        System.out.println("--------------------------------");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Customer Name: " + fullName);
        System.out.println("Account Type: " + accountType);
        System.out.println("Balance: $" + String.format("%.2f", balance));
        System.out.println("--------------------------------");
    }

    public void showFullDetails() {
        System.out.println("--------------------------------");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Full Name: " + fullName);
        System.out.println("Birth Date: " + birthDate);
        System.out.println("Identity Number: " + identityNumber);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phone);
        System.out.println("Address: " + address);
        System.out.println("Account Type: " + accountType);
        System.out.println("Balance: $" + String.format("%.2f", balance));
        System.out.println("--------------------------------");
    }

    public void showTransactionHistory() {
        System.out.println("\nTransaction history for account " + accountNumber + ":");

        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        for (String transaction : transactionHistory) {
            System.out.println("- " + transaction);
        }
    }
}
