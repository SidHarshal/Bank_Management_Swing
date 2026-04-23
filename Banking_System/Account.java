package Banking_System;

class Account{
    private int accountId;
    private int userId;
    private double balance;

    public Account(int accountId, int userId, double balance){
        this.accountId = accountId;
        this.userId = userId;
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }
}