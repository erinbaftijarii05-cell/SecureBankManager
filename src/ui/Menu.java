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

    // Open button , asks for name, type and starting balance than opens account
    private void openAccount() throws Exception {
        String name = JOptionPane.showInputDialog("Owner name:");
        if (name == null) return;

        Account.AccountType[] types = Account.AccountType.values();  // CURRENT and SAVINGS
        int t = JOptionPane.showOptionDialog(null, "Account type:", "Open Account",
                JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, types, types[0]);
        if (t < 0) return;

        BigDecimal start = askAmount("Starting balance:");
        if (start == null) return;

        Account a = bank.openAccount(name, types[t], start);
        JOptionPane.showMessageDialog(null, "Account #" + a.getId() + " opened for " + a.getOwnerName());
    }

    // View button: shows every account
    private void viewAccounts() throws Exception {
        StringBuilder list = new StringBuilder();
        for (Account a : bank.getAllAccounts()) {
            list.append("#").append(a.getId()).append("  ").append(a.getOwnerName())
                    .append("  ").append(a.getType()).append("  €").append(a.getBalance()).append("\n");  // one line per account
        }
        if (list.length() == 0) list.append("No accounts yet");
        JOptionPane.showMessageDialog(null, list.toString());
    }

    // Deposit button: adds money to an account
    private void deposit() throws Exception {
        Integer id = askId();
        if (id == null) return;
        BigDecimal amount = askAmount("Amount to deposit:");
        if (amount == null) return;
        Account a = bank.deposit(id, amount);
        JOptionPane.showMessageDialog(null, "Deposited €" + amount + ". New balance: €" + a.getBalance());  // show new balance
    }



}