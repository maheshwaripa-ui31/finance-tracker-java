# Personal Finance and Expense Tracking System

++
A console-based Java application to manage income, expenses, budgets, savings goals and monthly financial reports. Built as an Object-Oriented Programming project in Java.

## Problem Statement

Many people, especially students, don't track where their money goes. They overspend, miss their budgets and don't save regularly. This project provides a simple tool to record income and expenses, set category-wise budgets with automatic warnings, track savings goals, and view a monthly financial summary in one place.

## Features

- **Add Income and Expenses** with amount, category, description and automatic date
- **View Transaction History** for all income and expense records
- **Category-wise Budgets** that can be created or updated at any time
- **Automatic Budget Warning** shown right after adding an expense if the category limit is exceeded
- **Savings Goals** to create goals, add savings and view progress (target, saved, remaining)
- **Total Savings** across all goals
- **Monthly Financial Report** showing income, expenses, remaining balance, total savings and financial status
- **Input Validation** so invalid numbers, zero or negative amounts do not crash the program

## OOP Concepts Used

| Concept | Where it is used |
|---|---|
| **Abstraction** | `Transaction` is an abstract class with abstract methods `getType()`, `getSignedAmount()` and `displayDetails()` |
| **Inheritance** | `Income` and `Expense` extend `Transaction` |
| **Polymorphism** | Method overriding in `Income` and `Expense`; one `ArrayList<Transaction>` holds both and calls the correct `displayDetails()` at runtime |
| **Encapsulation** | Private fields with getters; validation inside `Budget.setLimit()` and `SavingsGoal.addSavings()` |

Other concepts: collections (`ArrayList`), exception handling (`try-catch`), `java.time` API (`LocalDate`, `YearMonth`), `instanceof`, static members.

## Class Overview

| Class | Description |
|---|---|
| `Transaction` (abstract) | Base class with amount, category, description and date |
| `Income` | Positive transaction; signed amount is `+amount` |
| `Expense` | Spending transaction; signed amount is `-amount` |
| `Budget` | Stores a category and its spending limit |
| `SavingsGoal` | Stores goal name, target amount and saved amount |
| `Main` | Menu, input handling and all program logic |

## Project Structure

```
Personal-Finance-Tracker/
├── Main.java
└── README.md
```

If you split the classes into separate files, use:

```
Transaction.java
Income.java
Expense.java
Budget.java
SavingsGoal.java
Main.java
```

## Requirements

- Java Development Kit (JDK) 8 or higher
- Any terminal or IDE (VS Code, IntelliJ IDEA, Eclipse, NetBeans)

## How to Run

```bash
# Compile
javac Main.java

# Run
java Main
```

If the classes are in separate files:

```bash
javac *.java
java Main
```

## Menu

```
==================================
 PERSONAL FINANCE MANAGEMENT SYSTEM
==================================
1. Add Income
2. Add Expense
3. View Transactions
4. Set Monthly Budget
5. View Budgets
6. Create Savings Goal
7. Add Savings
8. View Savings Goals
9. Monthly Financial Report
10. View Total Savings
0. Exit
```

## Sample Usage

1. Choose **4** and set a budget: `Food` with limit `2000`
2. Choose **1** and add income: `10000`, `Pocket Money`
3. Choose **2** and add an expense: `1500`, `Food`. The program says you are within budget
4. Choose **2** again and add `800` on `Food`. The program shows **Warning! Budget exceeded.**
5. Choose **6** and create a goal `Laptop` with target `50000`, then choose **7** to add savings
6. Choose **9** to see the monthly report

## Current Limitations

- Data is stored in memory (`ArrayList`), so it is **lost when the program exits**
- No database is connected in this version
- Budget spending is counted across all recorded expenses of a category, not only the current month
- Transactions always use today's date
- No edit or delete option for transactions

## Future Scope

- Database support using MySQL and JDBC, or file storage (CSV / serialization)
- Month-wise budgets
- Edit and delete transactions
- GUI using JavaFX or Swing
- User login system
- Charts and export of reports to CSV/PDF

## What We Learned

- Designing a program with classes and applying the four OOP principles
- Using abstraction and polymorphism to handle different transaction types in one list
- Input validation and exception handling
- Working with Java's date and time API
- Teamwork, dividing work and debugging together


