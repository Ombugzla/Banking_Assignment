# Group 5 Banking & Financial Transaction Management System

Java 17 + MySQL 8 + JDBC. This includes the four agreed member workstreams and a persistent database layer.

## Team allocation
- **Dennis:** `model/Account.java`, `model/Transaction.java`, `model/TransactionType.java`
- **Becky:** `model/SavingsAccount.java`, `model/CurrentAccount.java`
- **Sandra:** `model/FixedDepositAccount.java`, `service/BankService.java`, all `persistence` classes
- **Larry:** `Main.java`, `BankingModelTest.java`, UML, report and integration

## Important: follows the supplied guide's contract
The concurrent-work guide specifies `public void deposit(double amount)`, not `boolean`. This project preserves that signature. `BankService.deposit(accountNumber, amount)` returns boolean to report operation success.

## MySQL setup on Ubuntu
1. Install/start MySQL 8 and Maven; install JDK 17.
2. Run `sudo mysql < database/group5_banking.sql` (or `mysql -u root -p < database/group5_banking.sql`).
3. Configure credentials if needed:

```bash
export DB_USER=root
export DB_PASSWORD='your_password'
export DB_URL='jdbc:mysql://localhost:3306/group5_banking?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Africa/Nairobi'
```

4. From the project root:

```bash
mvn clean compile
mvn exec:java
```

Run model tests without needing MySQL:

```bash
mvn test-compile
mvn exec:java -Dexec.mainClass=banking.BankingModelTest
```

## Architecture
Main -> BankService -> BankRepository -> MySqlBankRepository -> MySQL. The account subclasses own withdrawal and interest rules. Prepared statements are used. Account balance updates and transaction inserts are committed in one SQL transaction.

## Design policies (not specified by lecturer)
- Savings interest: current balance × annual rate for one year.
- Current interest: 0% in this implementation.
- Fixed deposit: simple interest = principal × annual rate × (maturity months / 12).
- Savings withdrawals preserve configured minimum balance.
- Current account may use its configured overdraft.
- Fixed deposit cannot be withdrawn before maturity.
- Main asks for the rate and relevant limits at account creation.

The assignment itself does not require SQL; MySQL is an extension. The original group guide uses `double` and this project retains it for interface compatibility. For real financial software, use BigDecimal end-to-end. This is an educational demo, not production banking software.
