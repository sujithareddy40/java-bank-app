
import java.util.Scanner;

public class AtmApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double balance = 10000;
        int choice;
        int transactions = 0;

        // PIN verification
        int correctPin = 1234;
        int attempts = 3;
        boolean verified = false;

        System.out.println("===== WELCOME TO OUR BANK =====");

        while (attempts > 0) {

            System.out.print("Enter your 4-digit PIN: ");
            int enteredPin = sc.nextInt();

            if (enteredPin == correctPin) {
                verified = true;
                System.out.println("PIN verified successfully!");
                break;
            } else {
                attempts--;
                System.out.println("Incorrect PIN!");

                if (attempts > 0) {
                    System.out.println("Attempts remaining: " + attempts);
                }
            }
        }

        if (!verified) {
            System.out.println("Too many incorrect attempts. Account locked!");
            sc.close();
            return;
        }

        // Bank menu
        while (true) {

            System.out.println("\n===== BANK MENU =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Your current balance is: " + balance);
                    break;

                case 2:
                    System.out.print("Enter deposit amount: ");
                    double deposit = sc.nextDouble();

                    if (deposit <= 0) {
                        System.out.println("Invalid deposit amount!");
                    } else {
                        balance = balance + deposit;
                        transactions++;

                        System.out.println("Deposit successful!");
                        System.out.println("Updated balance: " + balance);
                    }
                    break;

                case 3:
                    System.out.print("Enter withdrawal amount: ");
                    double withdraw = sc.nextDouble();

                    if (withdraw <= 0) {
                        System.out.println("Invalid withdrawal amount!");
                    } else if (withdraw > balance) {
                        System.out.println("Insufficient balance!");
                    } else {
                        balance = balance - withdraw;
                        transactions++;

                        System.out.println("Withdrawal successful!");
                        System.out.println("Updated balance: " + balance);
                    }
                    break;

                case 4:
                    System.out.println("\nThank you for using our bank!");
                    System.out.println("Final balance: " + balance);
                    System.out.println("You made " + transactions + " transactions.");

                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Please select 1 to 4.");
                    // TODO: handle invalid input (Week 2)
            }
        }
    }
}
