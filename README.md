#Simple Banking System (Java OOP Project)

## Features

- Create new **Savings** or **Current** accounts
- **Deposit** and **Withdraw** money securely
- **Check balance** of individual accounts
- **View all existing accounts**
- Handles invalid transactions using **custom exceptions**
- Demonstrates real-world **OOP principles** cleanly

## Concepts Used

Concept | Description

**Encapsulation** | Account details are private and accessed via methods |
**Inheritance** | `SavingsAccount` and `CurrentAccount` extend the base `Account` class |
**Polymorphism** | Different `withdraw()` implementations for each account type |
**Abstraction** | `Account` is an abstract class with shared features |
**Exception Handling** | Custom `InsufficientFundsException` for transaction safety |

---

## Project Structure

BankingSystem/
│
├── Account.java
├── SavingsAccount.java
├── CurrentAccount.java
├── InsufficientFundsException.java
├── Bank.java
└── Main.java

## How It Works

1. **User Menu:**

Create Account

Deposit

Withdraw

Check Balance

Show All Accounts

Exit

2. On choosing “Create Account,” the user selects:

- Account type (Savings / Current)
- Account number
- Account holder name
- Initial deposit

3. System creates an account object dynamically and stores it in the bank.
4. User can perform transactions interactively.

---
