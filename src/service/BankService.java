package service;

import database.AccountDAO;
import model.Account;
import java.math.BigDecimal;
import java.sql.SQLException;

// The bank rules: checks deposits and withdrawals before saving
public class BankService {

    private  final AccountDAO accountDAO = new AccountDAO();

    // Opens a new account (name can't be empty)
    public Account openAccount(String name, Account.AccountType type, BigDecimal startBalance) throws SQLException {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name can't be empty");
        }
        if (startBalance.compareTo(BigDecimal.ZERO) < 0) {             // can't start below 0
            throw new IllegalArgumentException("Starting balance can't be negative");
        }

        // Creates a new account, but only if a name was entered
        Account account = new Account(0, name.trim(), type, startBalance);
        accountDAO.save(account);
        return account;
    }

    // Gets all accounts
    public java.util.List<Account> getAllAccounts() throws SQLException {
        return accountDAO.findAll();
    }


    // Adds money to an account
    public Account deposit(int id, BigDecimal amount) throws SQLException {

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {                        // checks amount is more than 0
            throw new IllegalArgumentException("Amount must be more than €0"); // stops it if not
        }

        Account account = accountDAO.findById(id);
        if (account == null) {                                         // account must exist
            throw new IllegalArgumentException("Account #" + id + " doesn't exist");
        }
        BigDecimal  newBalance = account.getBalance().add(amount);
        accountDAO.updateBalance(id , newBalance);
        account.setBalance(newBalance);
        return account;

    }

    // Takes money out, if there is  enough
    public Account withdraw(int id, BigDecimal amount) throws SQLException {

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {                        //checks amount is more than 0
            throw new IllegalArgumentException("Amount must be more than €0");
        }

        Account account = accountDAO.findById(id);                           //picks the account
        if (account == null) {                                         // account must exist
            throw new IllegalArgumentException("Account #" + id + " doesn't exist");
        }
        BigDecimal newBalance = account.getBalance().subtract(amount);

        if (newBalance.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Not enough money. Balance: €" + account.getBalance());
        }

        accountDAO.updateBalance(id, newBalance);
        account.setBalance(newBalance);
        return account;
    }
}
