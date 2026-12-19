package model;
import java.math.*;


public class Account {

    public enum AccountType{CURRENT , SAVINGS}

    private int id;
    private String ownerName;
    private AccountType type;
    private BigDecimal balance;


    public Account(int id , String ownerName , AccountType type , BigDecimal balance){
        this.id = id;
        this.ownerName = ownerName;
        this.type = type;
        this.balance = balance;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public AccountType getType() {
        return type;
    }

    public void setType(AccountType type) {
        this.type = type;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }
}
