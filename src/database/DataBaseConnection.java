package database;

import java.sql.*;

public class DataBaseConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/secure_bank";


    public static Connection getConnection() throws SQLException {
        String user = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");
        return DriverManager.getConnection(URL, user, password);
    }



}
