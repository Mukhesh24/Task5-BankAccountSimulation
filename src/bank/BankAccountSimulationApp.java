package bank;

import java.util.Collection;
import java.util.Scanner;

/**
 * Main application class running the Bank Account Simulation CLI.
 */
public class BankAccountSimulationApp {
    private static final Bank bank = new Bank();
    private static final Scanner scanner = new Scanner(System.in);

    // ANSI Escape Codes for CLI styling
    private static final String RESET = "\u001B[0m";
    private static final String RED = "\u001B[31m";
    private static final String GREEN = "\u001B[32m";
    private static final String YELLOW = "\u001B[33m";
    private static final String BLUE = "\u001B[34m";
    private static final String PURPLE = "\u001B[35m";
    private static final String CYAN = "\u001B[36m";
    private static final String WHITE_BOLD = "\u001B[1;37m";

    public static void main(String[] args) {
        seedDemoData();
        
        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = readIntegerInput("Enter your choice (1-9): ");
            
            switch (choice) {
                case 1:
                    createNewAccount();
                    break;
                case 2:
                    performDeposit();
                    break;
                case 3:
                    performWithdrawal();
                    break;
                case 4:
                    performTransfer();
                    break;
                case 5:
                    performApplyInterest();
                    break;
                case 6:
                    displayAccountInfo();
                    break;
                case 7:
                    printAccountStatement();
                    break;
                case 8:
                    listAllAccounts();
                    break;
                case 9:
                    System.out.println("\n" + GREEN + "Thank you for using Apex Union Bank. Goodbye!" + RESET);
                    running = false;
                    break;
                default:
                    System.out.println(RED + "Invalid choice! Please select an option between 1 and 9." + RESET);
            }
            if (running) {
                pressEnterToContinue();
            }
        }
    }

    private static void seedDemoData() {
        // Seed some pre-existing accounts for immediate testing
        bank.addAccount(new SavingsAccount("SAV-1001", "Alice Johnson", 1000.00, 3.5, 100.00));
        bank.addAccount(new CheckingAccount("CHK-2002", "Bob Smith", 500.00, 1000.00, 5.00));
        bank.addAccount(new SavingsAccount("SAV-1003", "Charlie Brown", 250.00, 2.0, 50.00));
    }

    private static void printMainMenu() {
        System.out.println("\n" + PURPLE + "==================================================" + RESET);
        System.out.println(WHITE_BOLD + "           APEX UNION BANKING SYSTEM" + RESET);
        System.out.println(PURPLE + "==================================================" + RESET);
        System.out.println(" 1. " + CYAN + "Create New Account" + RESET);
        System.out.println(" 2. " + CYAN + "Deposit Funds" + RESET);
        System.out.println(" 3. " + CYAN + "Withdraw Funds" + RESET);
        System.out.println(" 4. " + CYAN + "Transfer Money" + RESET);
        System.out.println(" 5. " + CYAN + "Apply Interest (Savings Account)" + RESET);
        System.out.println(" 6. " + CYAN + "Display Account Details" + RESET);
        System.out.println(" 7. " + CYAN + "Print Account Statement" + RESET);
        System.out.println(" 8. " + CYAN + "List All Accounts" + RESET);
        System.out.println(" 9. " + RED + "Exit" + RESET);
        System.out.println(PURPLE + "==================================================" + RESET);
    }

    private static void createNewAccount() {
        System.out.println("\n" + WHITE_BOLD + "--- Create New Account ---" + RESET);
        System.out.println("1. Savings Account");
        System.out.println("2. Checking Account");
        int typeChoice = readIntegerInput("Select account type (1-2): ");

        if (typeChoice != 1 && typeChoice != 2) {
            System.out.println(RED + "Invalid account type selection. Aborting." + RESET);
            return;
        }

        String accNumber = readStringInput("Enter unique Account Number (e.g. SAV-1004 / CHK-2003): ").trim();
        if (accNumber.isEmpty()) {
            System.out.println(RED + "Account number cannot be empty." + RESET);
            return;
        }

        if (bank.getAccount(accNumber) != null) {
            System.out.println(RED + "Error: Account number already exists." + RESET);
            return;
        }

        String holderName = readStringInput("Enter Account Holder Name: ").trim();
        if (holderName.isEmpty()) {
            System.out.println(RED + "Account holder name cannot be empty." + RESET);
            return;
        }

        double initialDeposit = readDoubleInput("Enter Initial Deposit Amount: ");
        if (initialDeposit < 0) {
            System.out.println(RED + "Initial deposit cannot be negative." + RESET);
            return;
        }

        BankAccount newAccount = null;

        if (typeChoice == 1) {
            // Savings Account
            System.out.println("\nSavings Account Settings (Press Enter to use defaults):");
            double interestRate = readDoubleInputOrDefault("Enter Interest Rate % (default 3.0%): ", 3.0);
            double minBalance = readDoubleInputOrDefault("Enter Minimum Balance $ (default $100.00): ", 100.00);

            if (initialDeposit < minBalance) {
                System.out.println(RED + "Warning: Initial deposit must be at least the minimum balance of $" + minBalance + " to create Savings Account." + RESET);
                return;
            }
            newAccount = new SavingsAccount(accNumber, holderName, initialDeposit, interestRate, minBalance);
        } else {
            // Checking Account
            System.out.println("\nChecking Account Settings (Press Enter to use defaults):");
            double overdraftLimit = readDoubleInputOrDefault("Enter Overdraft Limit $ (default $500.00): ", 500.00);
            double overdraftFee = readDoubleInputOrDefault("Enter Overdraft Fee $ (default $2.50): ", 2.50);
            
            newAccount = new CheckingAccount(accNumber, holderName, initialDeposit, overdraftLimit, overdraftFee);
        }

        if (bank.addAccount(newAccount)) {
            System.out.println("\n" + GREEN + "SUCCESS: Account created successfully!" + RESET);
            System.out.println("----------------------------------------");
            newAccount.displayDetails();
            System.out.println("----------------------------------------");
        } else {
            System.out.println(RED + "ERROR: Failed to register account." + RESET);
        }
    }

    private static void performDeposit() {
        System.out.println("\n" + WHITE_BOLD + "--- Deposit Funds ---" + RESET);
        String accNum = readStringInput("Enter Account Number: ").trim();
        BankAccount account = bank.getAccount(accNum);

        if (account == null) {
            System.out.println(RED + "Error: Account not found." + RESET);
            return;
        }

        double amount = readDoubleInput("Enter Amount to Deposit: ");
        if (account.deposit(amount)) {
            System.out.println("\n" + GREEN + "SUCCESS: Deposited $" + String.format("%,.2f", amount) + " into " + accNum + RESET);
            System.out.println("New Balance: " + GREEN + "$" + String.format("%,.2f", account.getBalance()) + RESET);
        } else {
            System.out.println(RED + "FAILURE: Deposit rejected. Amount must be positive." + RESET);
        }
    }

    private static void performWithdrawal() {
        System.out.println("\n" + WHITE_BOLD + "--- Withdraw Funds ---" + RESET);
        String accNum = readStringInput("Enter Account Number: ").trim();
        BankAccount account = bank.getAccount(accNum);

        if (account == null) {
            System.out.println(RED + "Error: Account not found." + RESET);
            return;
        }

        double amount = readDoubleInput("Enter Amount to Withdraw: ");
        if (account.withdraw(amount)) {
            System.out.println("\n" + GREEN + "SUCCESS: Withdrew $" + String.format("%,.2f", amount) + " from " + accNum + RESET);
            System.out.println("New Balance: " + GREEN + "$" + String.format("%,.2f", account.getBalance()) + RESET);
        } else {
            System.out.println(RED + "FAILURE: Withdrawal declined. Please review account restrictions or statement." + RESET);
        }
    }

    private static void performTransfer() {
        System.out.println("\n" + WHITE_BOLD + "--- Transfer Money ---" + RESET);
        String fromAccNum = readStringInput("Enter Sender Account Number: ").trim();
        String toAccNum = readStringInput("Enter Recipient Account Number: ").trim();
        double amount = readDoubleInput("Enter Amount to Transfer: ");

        if (amount <= 0) {
            System.out.println(RED + "Transfer amount must be positive." + RESET);
            return;
        }

        boolean transferSuccess = bank.transfer(fromAccNum, toAccNum, amount);

        if (transferSuccess) {
            System.out.println("\n" + GREEN + "SUCCESS: Transferred $" + String.format("%,.2f", amount) + " from " + fromAccNum + " to " + toAccNum + RESET);
            System.out.println("Sender " + fromAccNum + " New Balance: " + GREEN + "$" + String.format("%,.2f", bank.getAccount(fromAccNum).getBalance()) + RESET);
            System.out.println("Recipient " + toAccNum + " New Balance: " + GREEN + "$" + String.format("%,.2f", bank.getAccount(toAccNum).getBalance()) + RESET);
        } else {
            System.out.println(RED + "FAILURE: Transfer transaction aborted." + RESET);
        }
    }

    private static void performApplyInterest() {
        System.out.println("\n" + WHITE_BOLD + "--- Apply Interest (Savings Accounts) ---" + RESET);
        String accNum = readStringInput("Enter Savings Account Number: ").trim();
        BankAccount account = bank.getAccount(accNum);

        if (account == null) {
            System.out.println(RED + "Error: Account not found." + RESET);
            return;
        }

        if (!(account instanceof SavingsAccount)) {
            System.out.println(RED + "Error: Interest can only be applied to Savings Accounts." + RESET);
            return;
        }

        SavingsAccount savingsAccount = (SavingsAccount) account;
        double oldBalance = savingsAccount.getBalance();
        savingsAccount.applyInterest();
        double interestEarned = savingsAccount.getBalance() - oldBalance;

        System.out.println("\n" + GREEN + "SUCCESS: Interest applied to Savings Account " + accNum + RESET);
        System.out.printf("Interest Earned: %s$%,.2f%s (Rate: %.2f%%)\n", GREEN, interestEarned, RESET, savingsAccount.getInterestRate());
        System.out.println("New Balance: " + GREEN + "$" + String.format("%,.2f", savingsAccount.getBalance()) + RESET);
    }

    private static void displayAccountInfo() {
        System.out.println("\n" + WHITE_BOLD + "--- Account Details ---" + RESET);
        String accNum = readStringInput("Enter Account Number: ").trim();
        BankAccount account = bank.getAccount(accNum);

        if (account == null) {
            System.out.println(RED + "Error: Account not found." + RESET);
            return;
        }

        System.out.println("\n" + PURPLE + "----------------------------------------" + RESET);
        account.displayDetails();
        System.out.println(PURPLE + "----------------------------------------" + RESET);
    }

    private static void printAccountStatement() {
        System.out.println("\n" + WHITE_BOLD + "--- Account Statement ---" + RESET);
        String accNum = readStringInput("Enter Account Number: ").trim();
        BankAccount account = bank.getAccount(accNum);

        if (account == null) {
            System.out.println(RED + "Error: Account not found." + RESET);
            return;
        }

        account.printStatement();
    }

    private static void listAllAccounts() {
        Collection<BankAccount> allAccounts = bank.getAllAccounts();
        System.out.println("\n" + PURPLE + "==================================================================================" + RESET);
        System.out.println(WHITE_BOLD + "                                 ALL BANK ACCOUNTS" + RESET);
        System.out.println(PURPLE + "==================================================================================" + RESET);
        System.out.printf("%-12s | %-20s | %-16s | %-15s\n", "Acc Number", "Holder Name", "Account Type", "Current Balance");
        System.out.println("----------------------------------------------------------------------------------");

        for (BankAccount acc : allAccounts) {
            String typeStr = (acc instanceof SavingsAccount) ? "Savings" : "Checking";
            System.out.printf("%-12s | %-20s | %-16s | $%,-14.2f\n", 
                    acc.getAccountNumber(), 
                    acc.getAccountHolder(), 
                    typeStr, 
                    acc.getBalance());
        }
        System.out.println(PURPLE + "==================================================================================" + RESET);
    }

    // Input Helpers with Validation
    
    private static String readStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    private static int readIntegerInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println(RED + "Invalid format! Please enter an integer value." + RESET);
            }
        }
    }

    private static double readDoubleInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println(RED + "Invalid format! Please enter a numerical value." + RESET);
            }
        }
    }

    private static double readDoubleInputOrDefault(String prompt, double defaultValue) {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();
        if (input.isEmpty()) {
            return defaultValue;
        }
        try {
            return Double.parseDouble(input);
        } catch (NumberFormatException e) {
            System.out.println(YELLOW + "Invalid format. Utilizing default value: " + defaultValue + RESET);
            return defaultValue;
        }
    }

    private static void pressEnterToContinue() {
        System.out.println("\nPress Enter to return to the main menu...");
        scanner.nextLine();
    }
}
