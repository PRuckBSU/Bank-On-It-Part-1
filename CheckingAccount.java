import java.util.Scanner;

public class CheckingAccount implements HasMenu {

    private double balance;
    private Scanner scanner = new Scanner(System.in);

    // Constructors
    public CheckingAccount() {
        balance = 0.0;
    }

    public CheckingAccount(double balance) {
        this.balance = balance;
    }

    // Menu display
    public String menu() {
        System.out.println("\nAccount menu");
        System.out.println("0) quit");
        System.out.println("1) check balance");
        System.out.println("2) make a deposit");
        System.out.println("3) make a withdrawal");
        System.out.print("Please enter 0-3: ");
        return scanner.nextLine();
    }

    // Main loop
    public void start() {
        while (true) {
            int choice;

            try {
                choice = Integer.parseInt(menu());
            } catch (Exception e) {
                System.out.println("Invalid input");
                continue;
            }

            switch (choice) {
                case 1:
                    checkBalance();
                    break;
                case 2:
                    makeDeposit();
                    break;
                case 3:
                    makeWithdrawal();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    // Getters & Setters
    public double getBalance() {
        return balance;
    }

    public String getBalanceString() {
        return String.format("$%.2f", balance);
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    // Core actions
    public void checkBalance() {
        System.out.println("Checking balance...");
        System.out.println("Current balance: " + getBalanceString());
    }

    private double getDouble() {
        try {
            return Double.parseDouble(scanner.nextLine());
        } catch (Exception e) {
            System.out.println("Invalid number, using 0");
            return 0;
        }
    }

    public void makeDeposit() {
        System.out.println("Making a deposit...");
        System.out.print("How much to deposit? ");
        double amount = getDouble();
        balance += amount;
        System.out.println("New balance: " + getBalanceString());
    }

    public void makeWithdrawal() {
        System.out.println("Making a withdrawal...");
        System.out.print("How much to withdraw? ");
        double amount = getDouble();
        balance -= amount;
        System.out.println("New balance: " + getBalanceString());
    }

    // Test main
    public static void main(String[] args) {
        CheckingAccount account = new CheckingAccount();
        account.start();
    }
}
