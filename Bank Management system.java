import java.util.*;

class Account {
    private String accNumber;
    private String name;
    private double balance;

    public Account(String accNumber, String name, double balance) {
        this.accNumber = accNumber;
        this.name = name;
        this.balance = balance;
    }

    public String getAccNumber() {
        return accNumber;
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public boolean withdraw(double amount) {
        if (amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }

    public void displayDetails() {
        System.out.println("\n--- Account Details ---");
        System.out.println("Account Number: " + accNumber);
        System.out.println("Name: " + name);
        System.out.println("Balance: ₹" + balance);
    }
}

public class BankManagementSystem {

    static Scanner sc = new Scanner(System.in);
    static HashMap<String, Account> accounts = new HashMap<>();

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== BANK MANAGEMENT SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int ch = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (ch) {
                case 1 -> createAccount();
                case 2 -> depositMoney();
                case 3 -> withdrawMoney();
                case 4 -> checkBalance();
                case 5 -> {
                    System.out.println("Thank you for using the system!");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    // Create new account
    static void createAccount() {
        System.out.print("Enter Account Number: ");
        String accNo = sc.nextLine();

        if (accounts.containsKey(accNo)) {
            System.out.println("Account already exists!");
            return;
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Initial Deposit: ");
        double bal = sc.nextDouble();

        Account acc = new Account(accNo, name, bal);
        accounts.put(accNo, acc);

        System.out.println("Account created successfully!");
    }

    // Deposit
    static void depositMoney() {
        System.out.print("Enter Account Number: ");
        String accNo = sc.nextLine();

        Account acc = accounts.get(accNo);
        if (acc == null) {
            System.out.println("Account not found!");
            return;
        }

        System.out.print("Enter amount to deposit: ");
        double amt = sc.nextDouble();

        acc.deposit(amt);
        System.out.println("Amount deposited successfully!");
    }

    // Withdraw
    static void withdrawMoney() {
        System.out.print("Enter Account Number: ");
        String accNo = sc.nextLine();

        Account acc = accounts.get(accNo);
        if (acc == null) {
            System.out.println("Account not found!");
            return;
        }

        System.out.print("Enter amount to withdraw: ");
        double amt = sc.nextDouble();

        if (acc.withdraw(amt)) {
            System.out.println("Withdrawal successful!");
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    // Balance check
    static void checkBalance() {
        System.out.print("Enter Account Number: ");
        String accNo = sc.nextLine();

        Account acc = accounts.get(accNo);
        if (acc == null) {
            System.out.println("Account not found!");
            return;
        }

        acc.displayDetails();
    }
}