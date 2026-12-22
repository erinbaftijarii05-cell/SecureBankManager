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

## Security
- Uses PreparedStatement to stop SQL injection
- Uses BigDecimal for money so amounts are exact
- Database password isn't in the code, it's set in environment variables

## Built with
Java, MySQL, JDBC, IntelliJ

## How to run

### 1. Get the project
1. Install IntelliJ IDEA Community (free) from https://www.jetbrains.com/idea/download/
2. On this GitHub page, click Code > Download ZIP, then unzip it.
3. In IntelliJ, go to File > Open and pick the SecureBankManager folder.
4. If IntelliJ asks for a JDK, let it download one (21 or newer).

### 2. Install MySQL
Download MySQL 8.0 from https://dev.mysql.com/downloads/installer/ and install it.
It will ask you to make a root password. Write it down.

### 3. Create the database
1. Open MySQL 8.0 Command Line Client from the Start menu.
2. Type your root password and press Enter.
3. Type this (use your own path to setup.sql) and press Enter:
   source C:/path/to/SecureBankManager/setup.sql

### 4. Add the MySQL driver
In IntelliJ, open the lib folder, right-click mysql-connector-j-26.7.0.jar,
click Add as Library, then OK.

### 5. Add your MySQL login
1. Open Main.java and click Run once. It will fail, that's expected.
2. Click the dropdown next to the green Run button and pick Edit Configurations.
3. Click Main, then in Environment variables type:
   DB_USER=root;DB_PASSWORD=yourpassword
   (use your own root password)
4. Click Apply, then OK.

### 6. Run it
Click Run again. The menu opens with Open, View, Deposit, Withdraw and Exit.