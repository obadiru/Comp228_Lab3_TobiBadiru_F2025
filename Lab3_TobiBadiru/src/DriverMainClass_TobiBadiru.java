import java.util.Scanner;

public class DriverMainClass_TobiBadiru {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Run 1: Create BankAccount and Deposit ===");
        System.out.print("Enter Account #1 (BankAccount) - account number: ");
        String accNum1 = sc.nextLine();
        System.out.print("Enter initial balance for Account #1: ");
        double initBal1 = readDouble(sc);

        BankAccount_TB account1 = new BankAccount_TB(accNum1, initBal1);
        System.out.printf("Created %s%n", account1.toString());
        System.out.println("Deposit $1000 into account:");
        account1.deposit(1000.0);
        System.out.printf("New balance after depositing: $%.2f%n", account1.getBalance());

        System.out.println();
        System.out.println("=== Run 2: Create SavingsAccount and Withdraw $600 ===");
        System.out.print("Enter Account #2 (SavingsAccount) - account number: ");
        String accNum2 = sc.nextLine();
        System.out.print("Enter initial balance for Account #2 (must be >= $50): ");
        double initBal2 = readDouble(sc);

        SavingsAccount_TB savings1 = new SavingsAccount_TB(accNum2, initBal2);
        System.out.printf("Created Savings %s%n", savings1.toString());
        try {
            System.out.println("Withdraw $600 from account:");
            savings1.withdraw(600.0);
            System.out.printf("New balance after withdrawing: $%.2f%n", savings1.getBalance());
        } catch (IllegalArgumentException ex) {
            System.out.println(ex.getMessage());
        }

        System.out.println();
        System.out.println("=== Run 3: Create SavingsAccount and Attempt to Withdraw $2500 ===");
        System.out.print("Enter Account #3 (SavingsAccount) - account number: ");
        String accNum3 = sc.nextLine();
        System.out.print("Enter initial balance for Account #3 (must be >= $50): ");
        double initBal3 = readDouble(sc);

        SavingsAccount_TB savings2 = new SavingsAccount_TB(accNum3, initBal3);
        System.out.printf("Created Savings %s%n", savings2.toString());
        try {
            System.out.println("Attempt to withdraw $2500 from account:");
            savings2.withdraw(2500.0);
            System.out.printf("New balance after withdrawing: $%.2f%n", savings2.getBalance());
        } catch (IllegalArgumentException ex) {
            System.out.println(ex.getMessage());
        }

        sc.close();
    }

    // Helper to read a valid double even if user types bad input
    private static double readDouble(Scanner sc) {
        while (true) {
            String inp = sc.nextLine();
            try {
                return Double.parseDouble(inp.trim());
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }
}
