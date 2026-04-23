package Banking_System;

public class TestUser {
    public static void main(String[] args) {
        AccountService acc = new AccountService();

        acc.deposit(1, 500);
        acc.withdraw(1, 200);

        System.out.println(acc.getBalance(1));
    }
}
