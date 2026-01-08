package Inheritence;

import java.sql.Date;

public class Account {
    String accnum;
    double balance, interestRate;
    Date datecreated;

    public Account(String accno) {
        accnum = accno;
    }

    public double deposit(double depo) {
        balance += depo;
        return balance;
    }

    public void withdraw(double with) {
        balance -= with;
    }
}
