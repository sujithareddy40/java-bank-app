import java.util.Scanner;

public class AtmApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Array 1: accountData[0] = balance, accountData[1] = total transaction count
        double[] accountData = { 10000.0, 0 };

        // Array 2: pinHolder[0] = current 4-digit PIN stored as String
        String[] pinHolder = { "1234" };

        // Array 3: Stores the last 5 transactions (e.g., "DEP 1000.0")
        String[] history = new String[5];

        System.out.println("===== WELCOME TO OUR BANK =====");

        // Step 1: Verify PIN using a method
        if (!checkPin(sc, pinHolder)) {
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
            System.out.println("4. Mini Statement (Last 5 Transactions)");
            System.out.println("5. Change PIN");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            if (!sc.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number.");
                sc.next(); // clear bad input
                continue;
            }
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Your current balance is: " + accountData[0]);
                    break;

                case 2:
                    deposit(sc, accountData, history);
                    break;

                case 3:
                    withdraw(sc, accountData, history);
                    break;

                case 4:
                    showHistory(history, (int) accountData[1]);
                    break;

                case 5:
                    changePin(sc, pinHolder);
                    break;

                case 6:
                    System.out.println("\nThank you for using our bank!");
                    System.out.println("Final balance: " + accountData[0]);
                    System.out.println("You made " + (int) accountData[1] + " transactions.");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Please select 1 to 6.");
            }
        }
    }

    // Method 1: Verify 4-digit String PIN
    public static boolean checkPin(Scanner sc, String[] pinHolder) {
        int attempts = 3;

        while (attempts > 0) {
            System.out.print("Enter your 4-digit PIN: ");
            String enteredPin = sc.next();

            if (enteredPin.equals(pinHolder[0])) {
                System.out.println("PIN verified successfully!");
                return true;
            } else {
                attempts--;
                System.out.println("Incorrect PIN!");
                if (attempts > 0) {
                    System.out.println("Attempts remaining: " + attempts);
                }
            }
        }
        return false;
    }

    // Method 2: Deposit and record transaction
    public static void deposit(Scanner sc, double[] accountData, String[] history) {
        System.out.print("Enter deposit amount: ");
        double amount = sc.nextDouble();

        if (amount <= 0) {
            System.out.println("Invalid deposit amount!");
        } else {
            accountData[0] += amount; // Update balance
            accountData[1]++; // Increment total transactions
            recordTransaction(history, "DEP " + amount);

            System.out.println("Deposit successful!");
            System.out.println("Updated balance: " + accountData[0]);
        }
    }

    // Method 3: Withdraw and record transaction
    public static void withdraw(Scanner sc, double[] accountData, String[] history) {
        System.out.print("Enter withdrawal amount: ");
        double amount = sc.nextDouble();

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount!");
        } else if (amount > accountData[0]) {
            System.out.println("Insufficient balance!");
        } else {
            accountData[0] -= amount; // Update balance
            accountData[1]++; // Increment total transactions
            recordTransaction(history, "WD " + amount);

            System.out.println("Withdrawal successful!");
            System.out.println("Updated balance: " + accountData[0]);
        }
    }

    // Helper Method: Shifts old entries left so only the latest 5 remain in order
    public static void recordTransaction(String[] history, String entry) {
        for (int i = 0; i < history.length - 1; i++) {
            history[i] = history[i + 1];
        }
        history[history.length - 1] = entry;
    }

    // Method 4: Print the last 5 transactions
    public static void showHistory(String[] history, int totalTransactions) {
        System.out.println("\n--- MINI STATEMENT (Last 5) ---");
        if (totalTransactions == 0) {
            System.out.println("No transactions yet.");
            return;
        }

        for (String record : history) {
            if (record != null) {
                System.out.println(record);
            }
        }
    }

    // Method 5: Change PIN (Accepts only 4 digits)
    public static void changePin(Scanner sc, String[] pinHolder) {
        System.out.print("Enter new 4-digit PIN: ");
        String newPin = sc.next();

        // Regex "\\d{4}" checks that the string has length 4 and contains only digits
        // 0-9
        if (newPin.matches("\\d{4}")) {
            pinHolder[0] = newPin;
            System.out.println("PIN changed successfully!");
        } else {
            System.out.println("Invalid PIN! It must be exactly 4 digits (numbers only).");
        }
    }
}
