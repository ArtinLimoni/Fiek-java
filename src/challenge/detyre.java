package challenge;


import java.util.Scanner;
import java.util.Random;

public class detyre {
    public static void main(String[] args) {
        BankApp.run();
    }
}
class Transaction {
    private int reference;
    private String typeoftransaction;
    private double amount;

private Transaction(int reference, String typeoftransaction, double amount) {
    this.reference = reference;
    this.typeoftransaction = typeoftransaction;
    this.amount = amount;
}


public static Transaction getInstance(String type, double amount) {
    if (amount <= 0) {
        return null;
    }
//Nese e marrim qe referenca a transiksionit eshte 6 shifror
    Random random = new Random();
    int reference = 100000 + random.nextInt(900000);

    return new Transaction(reference, type, amount);
}

// Getters
public int getReference() {
    return this.reference;
}

public String getTypeoftransaction() {
    return this.typeoftransaction;
}

public double getAmount() {
    return this.amount;
}

public void displayDetails() {
        if (this.typeoftransaction.equals("Deposit")) {
            System.out.println("Ref: " + this.reference + " | " + this.typeoftransaction + " | " + this.amount + " EUR");
        } else {
            System.out.println("Ref: " + this.reference + " | " + this.typeoftransaction + " | -" + this.amount + " EUR");
        }
    }
}
class Bank {
    private String accountid;
    private String username;
    private double balance;
    private Transaction[] transactions;

    public Bank(String accountid, String username){
        this.accountid = accountid;
        this.username = username;
        this.balance = 0.0;
        this.transactions = new Transaction[10];
    }
    // getters
    public String getAccountid(){
        return this.accountid;
    }
    public String getUsername(){
        return this.username;
    }
    public double getBalance(){
        return this.balance;
    }
    public Transaction[] getTransactions(){
        return this.transactions;
    }

    // setters
    public void setUsername(String username){
        this.username = username;
    }
    public void setAccountid(String accountid){
        this.accountid = accountid;
    }
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid deposit amount!");
            return;
        }

        Transaction transaction = Transaction.getInstance("Deposit", amount);
        this.balance += amount;
        this.transactions = BankUtils.addTransaction(this.transactions, transaction);
    }
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount!");
            return;
        }

        if (amount > this.balance) {
            System.out.println("You don't have enough money in your bank account!");
            return;
        }
        Transaction transaction = challenge.Transaction.getInstance("Withdraw", amount);
        this.balance -= amount;
        this.transactions = BankUtils.addTransaction(this.transactions, transaction);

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
    public void displayDetails(){
        System.out.println("AccountId: " + this.accountid);
        System.out.println("Name: " + this.username);
        System.out.println("Balance: " + this.balance);
        System.out.println("Total Transactions: " + this.getTotalTransactions());
    }
    public void displayTransactionHistory() {
        System.out.println("======= TRANSACTION HISTORY =======");

        for (Transaction transaction : this.transactions) {
            if (transaction != null) {
                transaction.displayDetails();
            }
        }
        System.out.println("-----------------------------------");
        System.out.println("Current Balance: "+ this.balance);
        System.out.println("Total Transactions: " + this.getTotalTransactions());
    }
}

class BankUtils {
    public static  Transaction[] addTransaction(Transaction[] transactions, Transaction transaction){
        int index = challenge.BankUtils.getNextAvailableIndex(transactions);
        if(index == -1){
            transactions = challenge.BankUtils.extendTransactionArray(transactions);
            index = challenge.BankUtils.getNextAvailableIndex(transactions);
        }

        transactions[index] = transaction;

        return transactions;
    }

    public static int getNextAvailableIndex(Transaction[] transactions){ // [Grade(), Grade(), null]
        for(int i = 0; i < transactions.length; i++){
            if(transactions[i] == null){
                return i;
            }
        }
        return -1;
    }
    public static Transaction[] extendTransactionArray(Transaction[] transactions){
        Transaction[] newTransationArray = new Transaction[transactions.length + 10];
        for(int i = 0; i < transactions.length; i++){
            newTransationArray[i] = transactions[i];
        }
        return newTransationArray;
    }
}

class BankApp{
    private static Bank bank = null;

    public static void run(){
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while(running){
            BankApp.displayMenu();
            int userInput = scanner.nextInt();
            scanner.nextLine();
            switch (userInput){
                case 1:
                    BankApp.createOrUpdateAccountData(scanner);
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
                    break;
                default:
                    System.out.println("Invalid user input! Try again!");
            }
        }

    }
    private static void createOrUpdateAccountData(Scanner scanner){
        if(BankApp.bank == null){
            System.out.println("You are creating data now!");
            System.out.print("Type your AccountID: ");
            String accountid = scanner.next();
            System.out.print("Type your name: ");
            scanner.nextLine();
            String username = scanner.nextLine();
            BankApp.bank = new Bank(accountid,username);
        }else{
            System.out.println("You are updating data now!");
            System.out.print("Update AccountID: ");
            scanner.nextLine();
            String accountid = scanner.nextLine();
            System.out.print("Update your name: ");
            String username = scanner.nextLine();

            BankApp.bank.setUsername(username);
            BankApp.bank.setAccountid(accountid);
        }
    }
    private static void depositMoney(Scanner scanner) {
        if (BankApp.bank == null) {
            System.out.println("You need to create an account first!");
            return;
        }

        System.out.print("Enter deposit amount: ");
        double amount = Double.parseDouble(scanner.nextLine());

        BankApp.bank.deposit(amount);
    }

    private static void withdrawMoney(Scanner scanner) {
        if (BankApp.bank == null) {
            System.out.println("You need to create an account first!");
            return;
        }

        System.out.print("Enter withdrawal amount: ");
        double amount = Double.parseDouble(scanner.nextLine());

        BankApp.bank.withdraw(amount);
    }


    private static void displayAccountDetails(){
        if(BankApp.bank == null){
            System.out.println("You need to create an account first!");
            return;
        }
        BankApp.bank.displayDetails();
    }
    private static void displayTransactionHistory() {
        if (BankApp.bank == null) {
            System.out.println("You need to create an account first!");
            return;
        }

        BankApp.bank.displayTransactionHistory();
    }


    private static void displayMenu(){
        System.out.println("=============== BANK APP ===============");
        System.out.println("Press 1 to create/update bank account data");
        System.out.println("Press 2 to deposit money");
        System.out.println("Press 3 to withdraw money");
        System.out.println("Press 4 to display all data of the bank account");
        System.out.println("Press 5 to view the transaction history");
        System.out.println("Press 0 to exit!");
        System.out.print("User input: ");
    }

}