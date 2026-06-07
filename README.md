# ElevateLabs Bank — Java OOP Bank Account System

A console-based banking simulation built in Java, demonstrating core Object-Oriented Programming concepts including inheritance, polymorphism, method overriding, and constructor overloading.

---

## Project Structure

```
├── Bank.java            # Bank registry — manages all accounts
├── BankAccount.java     # Base account class with core banking logic
├── SavingsAccount.java  # Subclass with interest and minimum balance rules
├── CurrentAccount.java  # Subclass with overdraft support
├── Transaction.java     # Immutable record of a single transaction
└── BankApp.java         # Entry point — interactive CLI menu
```

---

## Features

- **Create accounts** — Savings or Current, with an optional initial deposit
- **Deposit & Withdraw** — with input validation and real-time balance updates
- **Transfer funds** — between any two accounts in the bank
- **Account statement** — formatted transaction history with timestamps
- **Apply interest** — annual interest calculation for Savings accounts
- **Overdraft support** — Current accounts allow withdrawals up to ₹10,000 beyond balance
- **Minimum balance enforcement** — Savings accounts maintain a ₹500 floor
- **Login system** — switch between accounts using account numbers

---

## OOP Concepts Demonstrated

| Concept | Where |
|---|---|
| **Inheritance** | `SavingsAccount` and `CurrentAccount` extend `BankAccount` |
| **Method Overriding** | `withdraw()` is overridden in both subclasses |
| **Constructor Overloading** | Multiple constructors in `BankAccount`, `SavingsAccount`, `CurrentAccount` |
| **Polymorphism** | `BankAccount` references hold `SavingsAccount`/`CurrentAccount` instances |
| **Encapsulation** | Private fields with getters; `balance` is `protected` for subclass access |
| **Static fields** | `accountCounter` auto-generates unique account numbers |

---

## Getting Started

### Prerequisites

- Java 17 or later (uses switch expressions and pattern matching)

### Compile

```bash
javac *.java
```

### Run

```bash
java BankApp
```

---

## Usage Walkthrough

```
  ╔══════════════════════════════════════════════╗
  ║        ELEVATELABS BANK SIMULATION           ║
  ║      Java OOP — Bank Account System          ║
  ╚══════════════════════════════════════════════╝

  ╔══════════ MAIN MENU ══════════╗
  ║  1. Create Savings Account    ║
  ║  2. Create Current Account    ║
  ║  3. Login to Account          ║
  ║  4. View All Accounts         ║
  ║  5. Exit                      ║
  ╚═══════════════════════════════╝
```

1. **Create an account** — choose Savings or Current, enter your name and initial deposit. You'll receive an account number (e.g. `ACC1001`).
2. **Login** — enter your account number to access the account menu.
3. **Transact** — deposit, withdraw, transfer, or view your statement.
4. **Apply interest** — available only on Savings accounts.
5. **Logout** — return to the main menu to switch accounts.

---

## Account Types

### Savings Account
- Default interest rate: **4% per annum**
- Minimum balance: **₹500** (withdrawals that would breach this are blocked)
- Interest is applied manually via the account menu

### Current Account
- Default overdraft limit: **₹10,000**
- Withdrawals beyond balance are allowed up to the overdraft limit
- Overdraft transactions are labelled separately in the statement

---

## Class Overview

### `BankAccount` (Base Class)
Handles deposits, withdrawals, transfers, and statement printing. Auto-generates account numbers using a static counter starting at `ACC1001`.

### `SavingsAccount`
Overrides `withdraw()` to enforce the ₹500 minimum balance. Adds `applyInterest()` and a configurable interest rate.

### `CurrentAccount`
Overrides `withdraw()` to allow overdraft up to the configured limit. Logs overdraft transactions distinctly.

### `Transaction`
Immutable value object storing the type, amount, resulting balance, and timestamp of each transaction.

### `Bank`
Acts as a registry — creates accounts, stores them in a list, and provides lookup by account number.

### `BankApp`
Interactive CLI driver. Uses a `Scanner` for input, with helper methods for safe integer and double parsing.

---

## Sample Account Statement

```
  ╔══════════════════════════════════════════════════════════════════╗
  ║  ACCOUNT STATEMENT — Alice                                       ║
  ║  Account No: ACC1001                                             ║
  ╠══════════════════════════════════════════════════════════════════╣
  [2025-06-07 10:00:00] DEPOSIT       | Amount:   +5000.00 | Balance:   5000.00
  [2025-06-07 10:01:00] WITHDRAWAL    | Amount:   -1500.00 | Balance:   3500.00
  ╠══════════════════════════════════════════════════════════════════╣
  ║  Current Balance: ₹3500.00                                       ║
  ╚══════════════════════════════════════════════════════════════════╝
```
