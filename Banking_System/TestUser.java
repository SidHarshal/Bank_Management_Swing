package Banking_System;

public class TestUser {
    public static void main(String[] args) {
        UserService us = new UserService();

        // Test register
        boolean reg = us.register("testuser", "1234");
        System.out.println("Register: " + reg);

        // Test login
        int userId = us.login("testuser", "1234");
        System.out.println("User ID: " + userId);
    }
}
