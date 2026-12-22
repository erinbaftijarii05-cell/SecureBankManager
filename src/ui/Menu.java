package ui;

import model.Account;
import service.BankService;
import javax.swing.*;
import java.math.BigDecimal;

// Popups for the bank app
public class Menu {

    private final BankService bank = new BankService();
    // asks for an account number, returns null if they press cancel
    private Integer askId() {
        String text = JOptionPane.showInputDialog("Account number:");
        if (text == null) return null;
        try {
            return Integer.parseInt(text.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Account number must be a number");
        }
    }

    // asks for an amount of money, returns null if they press cancel
    private BigDecimal askAmount(String message) {
        String text = JOptionPane.showInputDialog(message);
        if (text == null) return null;
        try {
            return new BigDecimal(text.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Please enter a valid amount");
        }
    }



}