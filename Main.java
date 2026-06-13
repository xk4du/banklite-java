import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static ArrayList<Account> accounts = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);
    static int nextAccountNumber = 1001;

    public static void main(String[] args) {
        int option;

        do {
            showMainMenu();
            option = readInt("Choose an option: ");

            switch (option) {
                case 1:
                    createAccount();
                    break;
                case 2:
                    listAccounts();
                    break;
                case 3:
                    depositMoney();
                    break;
                case 4:
                    withdrawMoney();
                    break;
                case 5:
                    showBalance();
                    break;
                case 6:
                    showAccountDetails();
                    break;
                case 7:
                    showTransactionHistory();
                    break;
                case 8:
                    updateContactInformation();
                    break;
                case 0:
                    System.out.println("\nThank you for using BankLite.");
                    System.out.println("Developed by David Poltergatt.");
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        } while (option != 0);
    }

    public static void showMainMenu() {
        System.out.println("\n=== BANKLITE JAVA ===");
        System.out.println("1 - Create account");
        System.out.println("2 - List accounts");
        System.out.println("3 - Deposit money");
        System.out.println("4 - Withdraw money");
        System.out.println("5 - Show balance");
        System.out.println("6 - Show account details");
        System.out.println("7 - Show transaction history");
        System.out.println("8 - Update contact information");
        System.out.println("0 - Exit");
    }

    public static void createAccount() {
        System.out.println("\n=== CREATE ACCOUNT ===");

        String fullName = readText("Full name: ");
        String birthDate = readText("Birth date (dd/mm/yyyy): ");
        String identityNumber = readText("Identity number: ");

        if (identityAlreadyExists(identityNumber)) {
            System.out.println("An account with this identity number already exists.");
            return;
        }

        String email = readText("Email: ");
        String phone = readText("Phone: ");
        String address = readText("Address: ");
        String accountType = chooseAccountType();

        Account account = new Account(
                nextAccountNumber,
                fullName,
                birthDate,
                identityNumber,
                email,
                phone,
                address,
                accountType
        );

        accounts.add(account);

        System.out.println("\nAccount created successfully!");
        System.out.println("Account number: " + nextAccountNumber);

        nextAccountNumber++;
    }

    public static String chooseAccountType() {
        int option;

        do {
            System.out.println("\nChoose account type:");
            System.out.println("1 - Checking account");
            System.out.println("2 - Savings account");
            option = readInt("Option: ");

            if (option == 1) {
                return "Checking account";
            }

            if (option == 2) {
                return "Savings account";
            }

            System.out.println("Invalid account type. Try again.");
        } while (true);
    }

    public static void listAccounts() {
        System.out.println("\n=== ACCOUNT LIST ===");

        if (accounts.isEmpty()) {
            System.out.println("No accounts registered.");
            return;
        }

        for (Account account : accounts) {
            account.showAccountSummary();
        }
    }

    public static void depositMoney() {
        System.out.println("\n=== DEPOSIT MONEY ===");

        Account account = findAccountByInput();

        if (account == null) {
            System.out.println("Account not found.");
            return;
        }

        double amount = readDouble("Deposit amount: ");

        if (amount <= 0) {
            System.out.println("Amount must be greater than zero.");
            return;
        }

        account.deposit(amount);
        System.out.println("Deposit completed successfully.");
    }

    public static void withdrawMoney() {
        System.out.println("\n=== WITHDRAW MONEY ===");

        Account account = findAccountByInput();

        if (account == null) {
            System.out.println("Account not found.");
            return;
        }

        double amount = readDouble("Withdraw amount: ");

        if (amount <= 0) {
            System.out.println("Amount must be greater than zero.");
            return;
        }

        boolean success = account.withdraw(amount);

        if (success) {
            System.out.println("Withdraw completed successfully.");
        } else {
            System.out.println("Insufficient balance.");
        }
    }

    public static void showBalance() {
        System.out.println("\n=== SHOW BALANCE ===");

        Account account = findAccountByInput();

        if (account == null) {
            System.out.println("Account not found.");
            return;
        }

        System.out.println("Current balance: $" + String.format("%.2f", account.getBalance()));
    }

    public static void showAccountDetails() {
        System.out.println("\n=== ACCOUNT DETAILS ===");

        Account account = findAccountByInput();

        if (account == null) {
            System.out.println("Account not found.");
            return;
        }

        account.showFullDetails();
    }

    public static void showTransactionHistory() {
        System.out.println("\n=== TRANSACTION HISTORY ===");

        Account account = findAccountByInput();

        if (account == null) {
            System.out.println("Account not found.");
            return;
        }

        account.showTransactionHistory();
    }

    public static void updateContactInformation() {
        System.out.println("\n=== UPDATE CONTACT INFORMATION ===");

        Account account = findAccountByInput();

        if (account == null) {
            System.out.println("Account not found.");
            return;
        }

        String email = readText("New email: ");
        String phone = readText("New phone: ");
        String address = readText("New address: ");

        account.updateContact(email, phone, address);

        System.out.println("Contact information updated successfully.");
    }

    public static Account findAccountByInput() {
        int accountNumber = readInt("Account number: ");
        return findAccountByNumber(accountNumber);
    }

    public static Account findAccountByNumber(int accountNumber) {
        for (Account account : accounts) {
            if (account.getAccountNumber() == accountNumber) {
                return account;
            }
        }

        return null;
    }

    public static boolean identityAlreadyExists(String identityNumber) {
        for (Account account : accounts) {
            if (account.getIdentityNumber().equalsIgnoreCase(identityNumber)) {
                return true;
            }
        }

        return false;
    }

    public static String readText(String message) {
        String value;

        do {
            System.out.print(message);
            value = scanner.nextLine().trim();

            if (value.isEmpty()) {
                System.out.println("This field cannot be empty.");
            }
        } while (value.isEmpty());

        return value;
    }

    public static int readInt(String message) {
        while (true) {
            try {
                System.out.print(message);
                int value = Integer.parseInt(scanner.nextLine());
                return value;
            } catch (NumberFormatException error) {
                System.out.println("Invalid number. Try again.");
            }
        }
    }

    public static double readDouble(String message) {
        while (true) {
            try {
                System.out.print(message);
                double value = Double.parseDouble(scanner.nextLine().replace(",", "."));
                return value;
            } catch (NumberFormatException error) {
                System.out.println("Invalid amount. Try again.");
            }
        }
    }
}
