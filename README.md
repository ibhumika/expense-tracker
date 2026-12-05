# Personal Expense Tracker

A console-based Java application to record daily expenses and see monthly spending by category. Data is stored in a MySQL database.

## Features
- Add, view, update and delete expenses (CRUD)
- View expenses for any month
- Monthly category-wise spending report with grand total
- Input validation with clear error messages (amount, date, category, title)
- Protection against SQL injection using `PreparedStatement`
- 12 JUnit 5 unit tests

## Tech Stack
Java 17+ · JDBC · MySQL 8 · Maven · JUnit 5 · Git & GitHub

## Project Structure
```
src/main/java/com/bhumika/expensetracker/
├── Main.java                  Console menu (presentation layer)
├── model/Expense.java         Data model for one expense
├── service/ExpenseService.java  Business rules
├── util/ExpenseValidator.java   Input validation
├── dao/ExpenseDAO.java        All SQL queries (JDBC)
└── db/DBConnection.java       Database connection from db.properties
src/test/java/.../ExpenseValidatorTest.java   JUnit 5 tests
schema.sql                     Database and table script
```

## Design
The app uses a **layered architecture**: `Main` (menu) → `ExpenseService` (validation and rules) → `ExpenseDAO` (SQL) → MySQL. Each layer has one job, so it can be changed or tested on its own. Money is stored as `BigDecimal` in Java and `DECIMAL(10,2)` in MySQL to avoid rounding errors.

## How to Run
1. Create the database: run `schema.sql` in MySQL.
2. Copy `src/main/resources/db.properties.example` to `db.properties` and enter your MySQL user and password.
3. Run the app:
   ```
   mvn compile exec:java
   ```
4. Run the tests:
   ```
   mvn test
   ```

## Sample Output
```
===== Personal Expense Tracker =====
Choose an option: 6
Year (e.g. 2026): 2026
Month (1-12): 12
CATEGORY          TOTAL (Rs)
FOOD                 1490.00
BILLS                1420.50
TRAVEL                500.00
GRAND TOTAL          3410.50
```

## Future Improvements
- User login and per-user expenses
- Monthly budget limits with warnings
- Export to CSV
- REST API with Spring Boot and a web front end