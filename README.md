# 🏦 Bank Account Simulation (Java OOP)

A lightweight, robust, and interactive terminal-based banking simulator written in Java. This application demonstrates the implementation of core Object-Oriented Programming (OOP) concepts, including abstraction, encapsulation, inheritance, method overriding, and polymorphism.

---

## 🌟 Key OOP Concepts Demonstrated

This project is built from the ground up to showcase key software design principles:

1. **Abstraction**: 
   - The base class [`BankAccount`](file:///c:/Users/mukes/OneDrive/Desktop/Elevate%20labs/Day-1%20Project/Task5-BankAccountSimulation/src/bank/BankAccount.java) is defined as `abstract`. It acts as a blueprint for specialized accounts, enforcing common behaviors (like `deposit`) while leaving specific implementation details (like `withdraw`) to the subclasses.
2. **Encapsulation**:
   - Fields such as `accountNumber`, `accountHolder`, and `balance` are kept `private` to safeguard against unauthorized modification from outside the class. Safe mutations occur exclusively through protected or public methods (`deposit`, `withdraw`, `setBalance`).
3. **Inheritance**:
   - [`SavingsAccount`](file:///c:/Users/mukes/OneDrive/Desktop/Elevate%20labs/Day-1%20Project/Task5-BankAccountSimulation/src/bank/SavingsAccount.java) and [`CheckingAccount`](file:///c:/Users/mukes/OneDrive/Desktop/Elevate%20labs/Day-1%20Project/Task5-BankAccountSimulation/src/bank/CheckingAccount.java) extend the abstract `BankAccount` class, acquiring its traits and adding specialized behavior (interest calculations, overdraft limits).
4. **Method Overriding**:
   - Subclasses override the abstract method `withdraw(double amount, String type, String notes)` to enforce distinct business rules (Savings accounts restrict withdrawals below a minimum balance, while Checking accounts permit overdrafts up to a limit).
   - Subclasses also override `displayDetails()` to print subclass-specific configurations (e.g., interest rate, overdraft fees) alongside base details.
5. **Polymorphism**:
   - The [`Bank`](file:///c:/Users/mukes/OneDrive/Desktop/Elevate%20labs/Day-1%20Project/Task5-BankAccountSimulation/src/bank/Bank.java) coordinates transfers and withdrawals by calling `withdraw()` on a generic `BankAccount` reference. JVM dynamically resolves the correct method at runtime depending on whether the account is Savings or Checking.

---

## 🛠️ Account & Business Logic Rules

### 📈 Savings Account
- **Interest Rate**: Accrues periodic interest based on a configurable percentage (e.g., `3.5%`).
- **Minimum Balance Limit**: Enforces a strict minimum balance (e.g., `$100.00`). If a withdrawal would drop the account balance below this threshold, it is automatically blocked and recorded as a failed transaction.

### 💳 Checking Account
- **Overdraft Limit**: Permits negative balances up to a custom limit (e.g., `$500.00`).
- **Overdraft Fee**: A transaction fee (e.g., `$2.50`) is charged for any withdrawal that utilizes the overdraft facility.
- **Overdraft Limit Enforcement**: Withdrawals that exceed the current balance plus the overdraft limit (including the overdraft fee) are rejected and logged.

### 🔄 Funds Transfer
- Coordinates transactions between accounts safely: the money is only deducted from the sender if their withdrawal rules approve it. Once approved, the funds are deposited into the receiver. The transaction logs are customized on both sides (labeled as "Transfer Out" and "Transfer In" with target details) to maintain auditing clarity.

---

## 📂 Project Structure

```text
Task5-BankAccountSimulation/
├── bin/                       # Compiled class files (Generated on build)
├── src/
│   └── bank/                  # Package namespace
│       ├── BankAccount.java             # Abstract base class
│       ├── SavingsAccount.java          # Subclass representing savings account
│       ├── CheckingAccount.java         # Subclass representing checking account
│       ├── Transaction.java             # Individual transaction model
│       ├── Bank.java                    # Bank manager and coordinator
│       └── BankAccountSimulationApp.java # CLI client runner and entrypoint
└── README.md                  # Project Documentation
```

---

## 🛠️ Requirements & Tech Stack
- **Java Development Kit (JDK)**: JDK 8 or higher (JDK 11+ recommended)
- **Terminal / Shell**: Command Prompt, PowerShell, or Bash (supports ANSI colors for maximum visual fidelity)

---

## 🚀 How to Run the Application

### 1. Compile the Code
Navigate to the `Task5-BankAccountSimulation` project directory and run:
```bash
javac -d bin src/bank/*.java
```
*Note: This compiles all the source files inside the `src/bank` package and places the output `.class` files in the `bin/` directory.*

### 2. Run the Application
Execute the compiled entry point:
```bash
java -cp bin bank.BankAccountSimulationApp
```

### 3. Pre-seeded Demo Accounts
The program starts pre-seeded with three demo accounts for immediate experimentation:
- **`SAV-1001`**: Savings Account for *Alice Johnson* (Balance: `$1000.00`, Rate: `3.5%`, Min Balance: `$100.00`)
- **`CHK-2002`**: Checking Account for *Bob Smith* (Balance: `$500.00`, Overdraft Limit: `$1000.00`, Overdraft Fee: `$5.00`)
- **`SAV-1003`**: Savings Account for *Charlie Brown* (Balance: `$250.00`, Rate: `2.0%`, Min Balance: `$50.00`)

---

## 📱 Interactive CLI Options

1. **Create New Account**: Create a new Savings or Checking Account. Prompts for custom parameters or uses default configurations (e.g. `$100.00` minimum balance for Savings, `$500.00` overdraft limit for Checking).
2. **Deposit Funds**: Deposit positive amounts into any registered account.
3. **Withdraw Funds**: Withdraw money from an account. Automatically triggers overdraft fees for Checking accounts or minimum balance blocks for Savings accounts.
4. **Transfer Money**: Move money between two accounts. Prompts for sender, receiver, and amount.
5. **Apply Interest**: Selects a Savings Account and calculates/credits interest to its balance.
6. **Display Account Details**: Prints structured account information, including account type, balance, and account-specific constraints.
7. **Print Account Statement**: Outputs a high-fidelity, color-coded statement displaying a tabular record of all transactions (deposits in green, standard withdrawals in cyan, and errors in red).
8. **List All Accounts**: Displays a overview of all active accounts in the banking system.
9. **Exit**: Gracefully exits the application.
