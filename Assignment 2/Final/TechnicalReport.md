 Banking and Financial Transaction Management System

## 1. Introduction
This project implements a Java application for Savings, Current and Fixed Deposit accounts. It demonstrates encapsulation, inheritance, abstraction, method overriding and runtime polymorphism. MySQL persistence is included as an extension so account and transaction data remain available after application restarts.

## 2. Requirements and functionality
The system creates the three account types, accepts deposits, enforces account-specific withdrawal rules, calculates interest, displays account details and transaction history, and rejects invalid operations. The console menu is the user interface. BankService coordinates operations and delegates the account rules to the selected Account object.

## 3. Object-oriented design
Account is an abstract parent containing account identity, balance and transaction history. Common deposit validation and transaction recording are shared. SavingsAccount, CurrentAccount and FixedDepositAccount inherit from Account and override withdraw() and calculateInterest(). A List<Account> can hold all three concrete types; calls through Account references invoke the actual subclass implementation at runtime.

## 4. Database design
The accounts table stores account number, holder, type, balance and account-specific policy values. The transactions table stores transaction ID, account number, type, amount, date/time and description. A foreign key links transactions to accounts. JDBC prepared statements are used by MySqlBankRepository. Balance changes and corresponding transaction inserts are committed together.

## 5. Testing
The model test runner covers savings minimum-balance rules, current overdraft rules, fixed-deposit maturity, invalid deposits, interest calculations and polymorphic method dispatch. Before submission, run the application against the group's MySQL server and record actual results for account creation, duplicate rejection, deposits, withdrawals, interest crediting, restart persistence and transaction history. Add actual screenshots and console output here; do not claim unrun tests passed.

| Test | Expected result | Actual result |
|---|---|---|
| Create each account type | Account saved | Fill after execution |
| Duplicate account number | Rejected | Fill after execution |
| Valid/invalid deposit | Correct balance/history or rejection | Fill after execution |
| Account-specific withdrawals | Each rule enforced | Fill after execution |
| Restart application | Accounts remain stored | Fill after execution |
| Polymorphic method calls | Subclass method executes | Fill after execution |

## 6. Conclusion and limitations
The system demonstrates the required OOP concepts and provides persistent storage through a separate repository layer. It retains double to match the agreed group interface; production financial systems should use BigDecimal and stronger security, authentication and audit controls. This is an educational assignment project.
