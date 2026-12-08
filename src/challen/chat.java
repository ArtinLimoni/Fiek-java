
package challen;

import java.util.Scanner;
import java.util.Random;
import java.util.Locale;

// Main class
public class chat {
    public static void main(String[] args) {
        BankApp.run();
    }
}

// Transaction - reference, type, amount
class Transaction {
    private int reference;
    private String type;
    private double amount;

    private Transaction(int reference, String type, double amount) {
        this.reference = reference;
        this.type = type;
        this.amount = amount;
    }

    public static Transaction getInstance(String type, double amount) {
        if (amount <= 0) {
            return null;
        }

        Random random = new Random();
        int reference = 100000 + random.nextInt(900000);

        return new Transaction(reference, type, amount);
    }

    // Getters
    public int getReference() {
        return this.reference;
    }

    public String getType() {
        return this.type;
    }

    public double getAmount() {
        return this.amount;
    }

    public void displayDetails() {
        if (this.type.equals("Depozitim")) {
            System.out.printf(
                    "Ref: %d | %-10s | +%.2f EUR%n",
                    this.reference, this.type, this.amount
            );
        } else {
            System.out.printf(
                    "Ref: %d | %-10s | -%.2f EUR%n",
                    this.reference, this.type, this.amount
            );
        }
    }
}

// BankAccount - name, account number, balance, transactions
class BankAccount {
    private String ownerName;
    private String accountNumber;
    private double balance;
    private Transaction[] transactions;

    public BankAccount(String ownerName, String accountNumber) {
        this.ownerName = ownerName;
        this.accountNumber = accountNumber;
        this.balance = 0.0;
        this.transactions = new Transaction[10];
    }

    // Getters
    public String getOwnerName() {
        return this.ownerName;
    }

    public String getAccountNumber() {
        return this.accountNumber;
    }

    public double getBalance() {
        return this.balance;
    }

    public Transaction[] getTransactions() {
        return this.transactions;
    }

    // Setters
    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid deposit amount!");
            return;
        }

        Transaction transaction =
                Transaction.getInstance("Depozitim", amount);

        this.balance += amount;
        this.transactions =
                BankUtils.addTransaction(this.transactions, transaction);

        System.out.println("Deposit completed successfully!");
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount!");
            return;
        }

        if (amount > this.balance) {
            System.out.println("Insufficient balance!");
            return;
        }

        Transaction transaction =
                Transaction.getInstance("Terheqje", amount);

        this.balance -= amount;
        this.transactions =
                BankUtils.addTransaction(this.transactions, transaction);

        System.out.println("Withdrawal completed successfully!");
    }

    public int getTotalTransactions() {
        int counter = 0;
        for (Transaction transaction : this.transactions) {
            if (transaction != null) {
                counter++;
            }
        }
        return counter;
    }

    public void displayDetails() {
        System.out.println("\n======= ACCOUNT DETAILS =======");
        System.out.println("Owner: " + this.ownerName);
        System.out.println("Account Number: " + this.accountNumber);
        System.out.printf("Balance: %.2f EUR%n", this.balance);
        System.out.println(
                "Total Transactions: " + this.getTotalTransactions()
        );
    }

    public void displayTransactionHistory() {
        System.out.println("\n======= TRANSACTION HISTORY =======\n");

        for (Transaction transaction : this.transactions) {
            if (transaction != null) {
                transaction.displayDetails();
            }
        }

        System.out.println("\n-----------------------------------");
        System.out.printf("Current Balance: %.2f EUR%n", this.balance);
        System.out.println(
                "Total Transactions: " + this.getTotalTransactions()
        );
    }
}

// BankUtils - helper methods for transactions
class BankUtils {

    public static Transaction[] addTransaction(
            Transaction[] transactions, Transaction transaction
    ) {
        int index = BankUtils.getNextAvailableIndex(transactions);

        if (index == -1) {
            transactions = BankUtils.extendTransactionArray(transactions);
            index = BankUtils.getNextAvailableIndex(transactions);
        }

        transactions[index] = transaction;

        return transactions;
    }

    public static int getNextAvailableIndex(Transaction[] transactions) {
        for (int i = 0; i < transactions.length; i++) {
            if (transactions[i] == null) {
                return i;
            }
        }

        return -1;
    }

    public static Transaction[] extendTransactionArray(
            Transaction[] transactions
    ) {
        Transaction[] newTransactions =
                new Transaction[transactions.length + 10];

        for (int i = 0; i < transactions.length; i++) {
            newTransactions[i] = transactions[i];
        }

        return newTransactions;
    }
}

// BankApp - application menu
class BankApp {

    private static BankAccount account = null;

    public static void run() {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            BankApp.displayMenu();

            int userInput = Integer.parseInt(scanner.nextLine());

            switch (userInput) {
                case 1:
                    BankApp.updateAccountData(scanner);
                    break;

                case 2:
                    BankApp.depositMoney(scanner);
                    break;

                case 3:
                    BankApp.withdrawMoney(scanner);
                    break;

                case 4:
                    BankApp.displayAccountDetails();
                    break;

                case 5:
                    BankApp.displayTransactionHistory();
                    break;

                case 0:
                    running = false;
                    System.out.println("Thank you for using BankApp!");
                    break;

                default:
                    System.out.println("Invalid user input! Try again!");
            }
        }
    }

    private static void updateAccountData(Scanner scanner) {
        if (BankApp.account == null) {
            System.out.println("You are creating a new account!");

            System.out.print("Enter owner name: ");
            String name = scanner.nextLine();

            System.out.print("Enter account number: ");
            String accountNumber = scanner.nextLine();

            BankApp.account = new BankAccount(name, accountNumber);

            System.out.println("Account created successfully!");

        } else {
            System.out.println("You are updating account data!");

            System.out.print("Update owner name: ");
            String name = scanner.nextLine();

            System.out.print("Update account number: ");
            String accountNumber = scanner.nextLine();

            BankApp.account.setOwnerName(name);
            BankApp.account.setAccountNumber(accountNumber);

            System.out.println("Account updated successfully!");
        }
    }

    private static void depositMoney(Scanner scanner) {
        if (BankApp.account == null) {
            System.out.println("You need to create an account first!");
            return;
        }

        System.out.print("Enter deposit amount: ");
        double amount = Double.parseDouble(scanner.nextLine());

        BankApp.account.deposit(amount);
    }

    private static void withdrawMoney(Scanner scanner) {
        if (BankApp.account == null) {
            System.out.println("You need to create an account first!");
            return;
        }

        System.out.print("Enter withdrawal amount: ");
        double amount = Double.parseDouble(scanner.nextLine());

        BankApp.account.withdraw(amount);
    }

    private static void displayAccountDetails() {
        if (BankApp.account == null) {
            System.out.println("You need to create an account first!");
            return;
        }

        BankApp.account.displayDetails();
    }

    private static void displayTransactionHistory() {
        if (BankApp.account == null) {
            System.out.println("You need to create an account first!");
            return;
        }

        BankApp.account.displayTransactionHistory();
    }

    private static void displayMenu() {
        System.out.println("\n======= BANK APP =======");
        System.out.println("1. Update account information");
        System.out.println("2. Deposit money");
        System.out.println("3. Withdraw money");
        System.out.println("4. Display account details");
        System.out.println("5. Display transaction history");
        System.out.println("0. Exit application");
        System.out.print("\nSelect an option: ");
    }
}

