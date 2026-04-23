package Banking_System;

import java.sql.*;

public class AccountService {

    public double getBalance(int userId) {
        String query = "Select balance From accounts where user_id = ?";
        try (Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(query);) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getDouble("balance");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0; // Balance couldn't be fetched
    }

    public boolean withdraw(int userId, double amount) {
        double balance = getBalance(userId); // Using previous method to get balance

        if (balance < amount || amount <= 0) {
            return false; // Insufficient Balance
        }

        String query = "UPDATE accounts SET balance = balance - ? WHERE user_id = ?";
        try (Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(query)) {
            ps.setDouble(1, amount);
            ps.setInt(2, userId);

            ps.executeUpdate();
            addTransaction(userId, "Withdraw", amount); // Adding to the Transactino Table
            return true;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean withdraw(int userId, int amount) {
        return withdraw(userId, (double) amount); // Using or Reusing Previous method to withdraw with double amount
    }

    public boolean deposit(int userId, double amount) {
        if (amount <= 0) {
            return false; // Invalid Amount
        }

        String query = "UPDATE accounts SET balance = balance + ? WHERE user_id = ?";

        try (Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(query)) {
            ps.setDouble(1, amount);
            ps.setInt(2, userId);

            ps.executeUpdate();
            addTransaction(userId, "Deposit", amount);
            return true;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean deposit(int userId, int amount) {
        return deposit(userId, (double) amount);
    }

    public void addTransaction(int userId, String type, double amount) {
        String getAccQuery = "SELECT account_id From accounts WHERE user_id = ?";

        try (Connection con = DBConnection.getConnection();
                PreparedStatement ps1 = con.prepareStatement(getAccQuery)) {
            ps1.setInt(1, userId);
            ResultSet rs = ps1.executeQuery();

            if (rs.next()) {
                int accountId = rs.getInt("account_id");

                String inserQuery = "INSERT INTO transactions(account_id, type, amount) VALUES(?, ?, ?)";
                PreparedStatement ps2 = con.prepareStatement(inserQuery);
                ps2.setInt(1, accountId);
                ps2.setString(2, type);
                ps2.setDouble(3, amount);

                ps2.executeUpdate();

            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void addTransaction(Connection con, int userId, String type, double amount) throws Exception {

        String getAccQuery = "SELECT account_id FROM accounts WHERE user_id = ?";
        try (PreparedStatement ps1 = con.prepareStatement(getAccQuery)) {

            ps1.setInt(1, userId);
            ResultSet rs = ps1.executeQuery();

            if (rs.next()) {
                int accountId = rs.getInt("account_id");

                String insertQuery = "INSERT INTO transactions(account_id, type, amount) VALUES(?, ?, ?)";
                try (PreparedStatement ps2 = con.prepareStatement(insertQuery)) {

                    ps2.setInt(1, accountId);
                    ps2.setString(2, type);
                    ps2.setDouble(3, amount);

                    ps2.executeUpdate();
                }
            }
        }
    }

    // Transfering from one account to other account
    public boolean transfer(int senderUserId, String recipientUsername, double amount) {

        if (amount <= 0) {
            return false;
        }

        Connection con = null;

        try {
            con = DBConnection.getConnection();
            con.setAutoCommit(false); // 🔥 START TRANSACTION

            // 🔹 1. Get recipient user_id
            String userQuery = "SELECT user_id FROM users WHERE username = ?";
            PreparedStatement ps1 = con.prepareStatement(userQuery);
            ps1.setString(1, recipientUsername);
            ResultSet rs1 = ps1.executeQuery();

            if (!rs1.next()) {
                con.rollback();
                return false;
            }

            int receiverUserId = rs1.getInt("user_id");

            if (receiverUserId == senderUserId) {
                con.rollback();
                return false;
            }

            // 🔹 2. Check balance
            String balanceQuery = "SELECT balance FROM accounts WHERE user_id = ?";
            PreparedStatement ps2 = con.prepareStatement(balanceQuery);
            ps2.setInt(1, senderUserId);
            ResultSet rs2 = ps2.executeQuery();

            if (!rs2.next()) {
                con.rollback();
                return false;
            }

            double balance = rs2.getDouble("balance");

            if (balance < amount) {
                con.rollback();
                return false;
            }

            // 🔹 3. Deduct from sender
            String deductQuery = "UPDATE accounts SET balance = balance - ? WHERE user_id = ?";
            PreparedStatement ps3 = con.prepareStatement(deductQuery);
            ps3.setDouble(1, amount);
            ps3.setInt(2, senderUserId);
            ps3.executeUpdate();

            // 🔹 4. Add to receiver
            String addQuery = "UPDATE accounts SET balance = balance + ? WHERE user_id = ?";
            PreparedStatement ps4 = con.prepareStatement(addQuery);
            ps4.setDouble(1, amount);
            ps4.setInt(2, receiverUserId);
            ps4.executeUpdate();

            // 🔹 5. Transactions
            addTransaction(con, senderUserId, "Transfer Out", amount);
            addTransaction(con, receiverUserId, "Transfer In", amount);

            con.commit(); // 🔥 SUCCESS
            return true;

        } catch (Exception e) {
            try {
                if (con != null) {
                    con.rollback(); // 🔥 ROLLBACK on error
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            e.printStackTrace();
        } finally {
            try {
                if (con != null) {
                    con.setAutoCommit(true); // 🔥 reset
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        return false;
    }

    public boolean transfer(int userId, String recipientUserName, int amount) {
        return transfer(userId, recipientUserName, (double) amount);
    }

    public java.util.List<Object[]> getTransactions(int userId) {
        java.util.List<Object[]> list = new java.util.ArrayList<>();
        String query = "SELECT t.type, t.amount, T.date " +
                "FROM transactions t " +
                "JOIN accounts a ON t.account_id = a.account_id " +
                "WHERE a.user_id = ? " +
                "ORDER BY t.date DESC";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Object[] row = {rs.getString("type"), rs.getDouble("amount"), rs.getDate("date")};
                list.add(row);
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

}
