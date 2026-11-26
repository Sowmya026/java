
import java.util.Scanner;

// Parent class
class BankAccount {

    // Encapsulation - Private variables
    private String accountHolderName;
    private long accountNumber;
    private double balance;

    // Constructor
    public BankAccount(String name, long accNo, double initialBalance) {
        this.accountHolderName = name;
        this.accountNumber = accNo;
        this.balance = initialBalance;
    }

    // Getter methods
    public String getAccountHolderName() {
        return accountHolderName;
    }

    public long getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Amount deposited successfully.");
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Withdraw method
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else {
            balance -= amount;
            System.out.println("Amount withdrawn successfully.");
        }
    }

    // Display account details
    public void displayDetails() {
        System.out.println("\n----- Account Details -----");
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: Rs. " + balance);
    }

    // Check balance
    public void checkBalance() {
        System.out.println("Available Balance: Rs. " + balance);
    }
}

// Inheritance
class SavingsAccount extends BankAccount {

    public SavingsAccount(String name, long accNo, double balance) {
        super(name, accNo, balance);
    }

    // Polymorphism - Method overriding
    @Override
    public void displayDetails() {
        System.out.println("\n----- Savings Account -----");
        super.displayDetails();
    }
}

// Main class
public class BankAccountManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        SavingsAccount account = null;

        int choice;

        do {
            System.out.println("\n===== BANK ACCOUNT MANAGEMENT =====");
            System.out.println("1. Create Bank Account");
            System.out.println("2. Display Account Details");
            System.out.println("3. Deposit Money");
            System.out.println("4. Withdraw Money");
            System.out.println("5. Check Account Balance");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    if (account != null) {
                        System.out.println("Account already exists.");
                        break;
                    }

                    sc.nextLine();

                    System.out.print("Enter Account Holder Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Account Number: ");
                    long accNo = sc.nextLong();

                    System.out.print("Enter Initial Balance: ");
                    double balance = sc.nextDouble();

                    if (name.trim().isEmpty() || accNo <= 0 || balance < 0) {
                        System.out.println("Invalid account details.");
                    } else {
                        account = new SavingsAccount(name, accNo, balance);
                        System.out.println("Account created successfully!");
                    }
                    break;

                case 2:
                    if (account != null) {
                        account.displayDetails();
                    } else {
                        System.out.println("Please create an account first.");
                    }
                    break;

                case 3:
                    if (account != null) {
                        System.out.print("Enter deposit amount: ");
                        double depositAmount = sc.nextDouble();
                        account.deposit(depositAmount);
                    } else {
                        System.out.println("Please create an account first.");
                    }
                    break;

                case 4:
                    if (account != null) {
                        System.out.print("Enter withdrawal amount: ");
                        double withdrawAmount = sc.nextDouble();
                        account.withdraw(withdrawAmount);
                    } else {
                        System.out.println("Please create an account first.");
                    }
                    break;

                case 5:
                    if (account != null) {
                        account.checkBalance();
                    } else {
                        System.out.println("Please create an account first.");
                    }
                    break;

                case 6:
                    System.out.println("Thank you for using our banking system!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 6);

        sc.close();
    }
}
