# Bank Account Management System 🏦

A robust Java console application designed to manage bank accounts, perform transactions, and persist data. This project serves as a synthesis application to demonstrate core Object-Oriented Programming (OOP) concepts, file I/O operations, input validation, and exception handling in Java.

## 🚀 Features

- **Account Creation**: Register new bank accounts with unique numeric identifiers.
- **Account Listing & Search**: Retrieve details of all registered accounts or search for a specific account using its unique ID.
- **Secure Transactions**: Perform deposits and withdrawals with real-time validation (preventing negative amounts and overdrafts).
- **Account Deletion**: Remove accounts securely from the manager.
- **Data Persistence**: Automatic saving and loading of all account data to/from a flat text file (`comptes.txt`).
- **Crash Prevention**: Robust console input handling using string parsing to prevent application failure on invalid inputs.

## 📂 Project Architecture

The application is structured into three main classes to ensure separation of concerns:

1. **[Compte.java](src/Compte.java)**: The core model class representing a bank account (ID, Owner Name, and Balance). It encapsulates its state and contains the core business logic for transactions (`depot` and `retrait`).
2. **[BanqueManager.java](src/BanqueManager.java)**: The business logic controller. It manages the collection of bank accounts, checks for duplicate IDs, and handles writing to and reading from `comptes.txt`.
3. **[Main.java](src/Main.java)**: The user interface layer. It manages the application's CLI menu loop, processes inputs, and validates user actions.

## ⚙️ Core Concepts Demonstrated

- **Encapsulation**: Attributes in `Compte` are private and only exposed via appropriate getters, securing the integrity of account data.
- **File I/O**: Implementation of Java's `BufferedReader`, `BufferedWriter`, `FileReader`, and `FileWriter` using modern *try-with-resources* for efficient resource management.
- **Robust Exception Handling**: Extensive use of `try-catch` blocks to catch `NumberFormatException` and `IOException` ensuring the app never crashes on bad user inputs or missing files.

## 🛠️ How to Run the Application

To compile and run this console application locally, follow these steps:

1. **Compile the source files**:
   Navigate to the project root and run:
   ```bash
   javac src/*.java -d bin
   ```

2. **Execute the application**:
   Run the compiled bytecode:
   ```bash
   java -cp bin Main
   ```
