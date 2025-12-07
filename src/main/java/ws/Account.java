package ws;

import java.util.Date;

public class Account {
    private int code = 0;
    private double balance = 0;
    private Date createAt = new Date();

    public Account(int code, double balance, Date createAt) {
        this.code = code;
        this.balance = balance;
        this.createAt = createAt;
    }

    public int getCode() {
        return code;
    }

    public double getBalance() {
        return balance;
    }

    public Date getCreateAt() {
        return createAt;
    }

    public Account() {
    }

    public void setCode(int code) {
        this.code = code;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void setCreateAt(Date createAt) {
        this.createAt = createAt;
    }
}
