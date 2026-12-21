package database;


import model.Account;
import java.math.*;
import java.sql.*;
import java.util.*;

//saves and loads account into the database
public class AccountDAO {

    public void  save (Account account)throws SQLException{
        String sql = "INSERT INTO accounts (owner_name, account_type, balance) VALUES (?, ?, ?)";

        try(Connection connection = DataBaseConnection.getConnection();
        PreparedStatement stmt = connection.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)) {


            stmt.setString(1 , account.getOwnerName()); //name
            stmt.setString(2, account.getType().name()); //Current/Savings?
            stmt.setBigDecimal(3 , account.getBalance()); // balance?
            stmt.executeUpdate();  //Saves Rows


            ResultSet keys  = stmt.getGeneratedKeys();
            if(keys.next()){
                account.setId(keys.getInt(1));
            }
        }
    }


    // Gets all accounts from the database as a list
    public List<Account> findAll() throws SQLException {
        String sql = "SELECT * FROM accounts";
        List<Account> accounts = new ArrayList<>();

        try (Connection connection = DataBaseConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                accounts.add(new Account(
                        rs.getInt("account_id"),
                        rs.getString("owner_name"),
                        Account.AccountType.valueOf(rs.getString("account_type")),
                        rs.getBigDecimal("balance")));
            }
        }
        return accounts;
    }

    // Gets one account by its ID, or null if it doesn't exist
    public Account findById(int id) throws SQLException {
        String sql = "SELECT * FROM accounts WHERE account_id = ?";   // only the row with this id

        try (Connection connection = DataBaseConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Account(
                        rs.getInt("account_id"),
                        rs.getString("owner_name"),
                        Account.AccountType.valueOf(rs.getString("account_type")),
                        rs.getBigDecimal("balance"));
            }
        }
        return null;
    }

    // Changes the balance of the picked account
    public void updateBalance(int id, java.math.BigDecimal newBalance) throws SQLException {
        String sql = "UPDATE accounts SET balance = ? WHERE account_id = ?";

        try (Connection connection = DataBaseConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setBigDecimal(1, newBalance);   // 1st ? = new balance
            stmt.setInt(2, id);
            stmt.executeUpdate();
        }
    }

}