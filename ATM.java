import java.util.Scanner;

public class ATM {
    private Syntecxhub_Account account;
    private Scanner sc;

    public ATM(Syntecxhub_Account account) {
        this.account = account;
        sc = new Scanner(System.in);
    }

    public boolean verifyPIN() {
        System.out.print("Enter your PIN: ");
        int enteredPin = sc.nextInt();
        return enteredPin == account.getPin();
    }

    public void startSession() {
        int choice;
        do {
            showMenu();
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    checkBalance();
                    break;
                case 2:
                    deposit();
                    break;
                case 3:
                    withdraw();
                    break;
                case 4:
                    System.out.println(
                        "Logged out successfully. Account No: " 
                        + account.getAccountNumber()
                    );
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 4);
    }

    private void showMenu() {
        System.out.println("\n===== ATM MENU =====");
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Exit");
        System.out.print("Choose an option: ");
    }

    private void checkBalance() {
        System.out.println("Current Balance: Rs. " + account.getBalance());
    }

    private void deposit() {
        System.out.print("Enter deposit amount: Rs. ");
        double amount = sc.nextDouble();

        if (amount > 0) {
            account.deposit(amount);
            System.out.println("Amount deposited successfully.");
            System.out.println("Updated Balance: Rs. " + account.getBalance());
        } else {
            System.out.println("Invalid amount.");
        }
    }

    private void withdraw() {
        System.out.print("Enter withdrawal amount: Rs. ");
        double amount = sc.nextDouble();

        if (amount > 0 && account.withdraw(amount)) {
            System.out.println("Please collect your cash.");
            System.out.println("Remaining Balance: Rs. " + account.getBalance());
        } else {
            System.out.println("Insufficient balance or invalid amount.");
        }
    }
}
