🏧 ATM Interface (Java Project)

📋 Project Description

This project simulates a simple ATM (Automated Teller Machine) interface using Object-Oriented Programming (OOP) concepts in Java.
It allows the user to check balance, deposit money, and withdraw money securely through a console-based interface.


---

🎯 Objectives

To understand and apply the concept of classes and objects in Java.

To demonstrate encapsulation by using private variables and public methods.

To build an interactive console application that performs basic banking operations.



---

⚙️ Features

✅ Check account balance
✅ Deposit money
✅ Withdraw money (with balance validation)
✅ Simple text-based user interface
✅ Input validation and error handling


---

🏗️ Project Structure

ATM_Interface/
│
├── BankAccount.java   # Represents user's bank account and balance operations
├── ATM.java           # Handles user interface and connects with BankAccount
└── Main.java          # Entry point of the program


---

📜 Class Overview

1️⃣ BankAccount

Stores and manages the user's account balance.

Provides methods:

deposit(double amount)

withdraw(double amount)

getBalance()



2️⃣ ATM

Represents the ATM machine interface.

Provides options to deposit, withdraw, check balance, or exit.

Uses a Scanner object for user input.


3️⃣ Main

Entry point of the program.

Creates a BankAccount object and passes it to the ATM class to start the interface.



---

💻 How to Run

1. Make sure all .java files are in the same folder.


2. Open terminal or command prompt inside that folder.


3. Compile the program:

javac *.java


4. Run the main class:

java Main




---

🧪 Sample Output

===== ATM MENU =====
1. Check Balance
2. Deposit Money
3. Withdraw Money
4. Exit
Choose an option: 1
Your balance: ₹5000.0

Choose an option: 2
Enter amount to deposit: ₹1000
Deposited ₹1000.0
Your new balance: ₹6000.0




Concepts Used 

Object-Oriented Programming (OOP)

Encapsulation

Classes and Objects

Methods and Constructors

Input Handling using Scanner



