
import database.*;
import model.*;
import java.math.*;
import java.sql.*;

public class Main {
    public static void main(String [] args){

        try (Connection connection = DataBaseConnection.getConnection()){
            System.out.println("Connected to Secure_Bank!!");


            System.out.println("All Accounts : ");
            for(Account a  : new AccountDAO().findAll()){
                System.out.println("#" + a.getId() + "  " + a.getOwnerName() + "  " + a.getType() + "  €" + a.getBalance());
            }



        } catch (Exception e) {
            System.out.println("failed" + e.getMessage());
        }



    }



}
