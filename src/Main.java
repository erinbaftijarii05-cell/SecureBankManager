
import database.*;
import model.*;
import java.math.*;
import java.sql.*;
import service.*;

public class Main {
    public static void main(String [] args){

        try (Connection connection = DataBaseConnection.getConnection()){
            System.out.println("Connected to Secure_Bank!!");


            System.out.println("All Accounts : ");
            for(Account a  : new AccountDAO().findAll()){
                System.out.println("#" + a.getId() + "  " + a.getOwnerName() + "  " + a.getType() + "  €" + a.getBalance());
            }

            Account acc = new BankService().deposit(1 , new BigDecimal("20"));
            System.out.println("Deposited €20. New balance: €" + acc.getBalance());



        } catch (Exception e) {
            System.out.println("failed" + e.getMessage());
        }



    }



}
