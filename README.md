# SecureBankManager

A bank account app made with Java and MySQL. You can open accounts, see all
accounts, and deposit or withdraw money. Everything is saved in a MySQL database.

## Features
- Open a current or savings account
- View all accounts
- Deposit money
- Withdraw money

## How it works
- Menu shows the popups
- BankService checks the rules before anything is saved
- AccountDAO runs the SQL to save and load accounts
- DataBaseConnection connects to MySQL

## Rules
- Name can't be empty
- Starting balance can't be negative
- Amounts have to be more than 0
- You can't withdraw more than you have
- The account has to exist

## Other things
- Uses PreparedStatement to stop SQL injection
- Uses BigDecimal for money so amounts are exact
- Database password isn't in the code, it's set in environment variables

## Built with
Java, MySQL, JDBC, IntelliJ

## How to run
1. Install MySQL and run setup.sql to make the database
2. Open the project in IntelliJ and add lib/mysql-connector-j-26.7.0.jar as a library
3. In Run > Edit Configurations, add DB_USER=root;DB_PASSWORD=yourpassword
4. Run Main.java

The transactions table in setup.sql is for a history feature I'm adding next.