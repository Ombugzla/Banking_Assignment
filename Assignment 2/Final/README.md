# Group 5 Banking & Financial Transaction Management System

OOP 2 – Assignment 2 – Project 1. A Java 17 console application with Savings, Current and Fixed Deposit accounts, backed by MySQL through JDBC.

## Team allocation
- **Dennis:** `Account.java`, `Transaction.java`, `TransactionType.java` (package `banking.model`)
- **Becky:** `SavingsAccount.java`, `CurrentAccount.java` (package `banking.model`)
- **Sandra:** `FixedDepositAccount.java` (`banking.model`), `BankService.java` (`banking.service`), `BankRepository.java`, `MySqlBankRepository.java`, `DatabaseConnection.java` (`banking.persistence`)
- **Larry:** `Main.java`, `BankingModelTest.java` (package `banking`), UML, report and integration

## Project files
| File | Purpose |
|---|---|
| `*.java` | Source code (each file declares its package) |
| `group5_banking.sql` | Creates the `group5_banking` database and its two tables |
| `BankingSystemUML.puml` | UML class diagram (PlantUML) |
| `TechnicalReport.md` | Technical report |
| `pom.xml` | Optional Maven build (see Option B) |

## Requirements
- JDK 17 or newer
- MySQL 8 (or compatible) running locally
- The MySQL JDBC driver jar, `mysql-connector-j-9.5.0.jar` (download it from Maven Central and keep it in the project folder)

## 1. Set up the database
Run the script once. It creates the database and the `accounts` and `transactions` tables:

```bash
mysql -u root -p < group5_banking.sql
```

The program connects with these defaults unless you override them: user `bankuser`, password `bankpass123`, database `group5_banking`. The script does **not** create that user, so either create it:

```sql
CREATE USER IF NOT EXISTS 'bankuser'@'localhost' IDENTIFIED BY 'bankpass123';
GRANT ALL PRIVILEGES ON group5_banking.* TO 'bankuser'@'localhost';
FLUSH PRIVILEGES;
```

or use your own account by setting environment variables before running:

```bash
# Linux / macOS
export DB_USER=root
export DB_PASSWORD='your_password'
export DB_URL='jdbc:mysql://localhost:3306/group5_banking?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Africa/Nairobi'
```

```bat
:: Windows (cmd)
set DB_USER=root
set DB_PASSWORD=your_password
```

## 2. Build and run

### Option A – plain `javac` (works with the files as they are, all in one folder)
Run these from the folder that contains the `.java` files. The `-d .` option creates the `banking/` package folders for you.

```bash
javac -d . *.java
java -cp ".:mysql-connector-j-9.5.0.jar" banking.Main
```

On Windows replace `:` with `;` in the classpath:

```bat
java -cp ".;mysql-connector-j-9.5.0.jar" banking.Main
```

Recompile after every code change. Old `.class` files keep running the old code.

### Option B – Maven
Maven only compiles files inside `src/main/java`. Arrange the files like this first:

```
src/main/java/banking/Main.java
src/main/java/banking/model/            (Account, Transaction, TransactionType,
                                         SavingsAccount, CurrentAccount, FixedDepositAccount)
src/main/java/banking/service/BankService.java
src/main/java/banking/persistence/      (BankRepository, MySqlBankRepository, DatabaseConnection)
src/test/java/banking/BankingModelTest.java
```

Then, from the folder containing `pom.xml`:

```bash
mvn clean compile
mvn exec:java
```

## 3. Run the model tests (no database needed)

```bash
# Option A
java -cp . banking.BankingModelTest

# Option B
mvn test-compile
mvn exec:java -Dexec.mainClass=banking.BankingModelTest
```

The runner prints `[PASS]` or `[FAIL]` for 11 checks covering savings, current and fixed deposit withdrawal rules, the three interest calculations, invalid deposits and polymorphic dispatch.

## Using the program
When it starts, the program checks the database connection. If that fails it prints a message and stops (check the setup above). The menu then offers:

| Option | Action |
|---|---|
| 1 | Create a Savings account (asks for rate in % and minimum balance) |
| 2 | Create a Current account (asks for overdraft limit) |
| 3 | Create a Fixed Deposit account (asks for principal, rate in % and maturity months; opens today) |
| 4 | Deposit |
| 5 | Withdraw (each account type applies its own rule) |
| 6 | Calculate interest (shows the amount, changes nothing) |
| 7 | Credit interest (adds it to the balance and records an `INTEREST_CREDIT` transaction) |
| 8 | View one account |
| 9 | View transaction history |
| 10 | View all accounts |
| 0 | Exit |

## Architecture
`Main` -> `BankService` -> `BankRepository` (interface) -> `MySqlBankRepository` -> MySQL.

- The account subclasses own the withdrawal and interest rules, so the service never checks the account type.
- `BankService` loads the account from MySQL for every operation, applies the rule, and saves the result.
- A balance change and its transaction are saved together in one SQL transaction, so they can never disagree.
- All queries use prepared statements.

## Design policies (not specified by the lecturer)
- **Savings:** interest is the current balance x annual rate (one year). A withdrawal must leave at least the minimum balance.
- **Current:** may go overdrawn up to the overdraft limit. Interest is 0%.
- **Fixed deposit:** simple interest = balance x annual rate x (maturity months / 12). No withdrawals before maturity, and no more than the balance after maturity.
- A new account's opening balance is stored directly and is not recorded as a transaction.
- Withdrawals return `true` or `false` only, so a rejection does not say which rule caused it.

## Known limitations
- Interest crediting (option 7) is not limited: nothing records when interest was last credited, so it can be repeated, and for a fixed deposit it can be credited before maturity.
- Money uses `double`, as the group guide required. MySQL stores two decimal places. Real banking software should use `BigDecimal`.
- The program is designed for a single console user and has no protection against two sessions changing the same account at once.
- The default database password is in the source code. Override it with `DB_PASSWORD`.

This is an educational demo, not production banking software.
