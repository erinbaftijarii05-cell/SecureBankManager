package service;

import database.AccountDAO;
import model.Account;
import java.math.BigDecimal;
import java.sql.SQLException;

// The bank rules: checks deposits and withdrawals before saving
public class BankService {

    private  final AccountDAO accountDAO = new AccountDAO();


    // Adds money to an account
    public Account deposit(int id, BigDecimal amount) throws SQLException {

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {                        // checks amount is more than 0
            throw new IllegalArgumentException("Amount must be more than €0"); // stops it if not
        }

        Account account = accountDAO.findById(id);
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
        BigDecimal newBalance = account.getBalance().subtract(amount);

        if (newBalance.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Not enough money. Balance: €" + account.getBalance());
        }

        accountDAO.updateBalance(id, newBalance);
        account.setBalance(newBalance);
        return account;
    }
}
