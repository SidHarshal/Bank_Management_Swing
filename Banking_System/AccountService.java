package Banking_System;

import java.sql.*;

public class AccountService {

    public double getBalance(int userId){
        String query = "Select balance From accounts where user_id = ?";
        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query);)
            {
                ps.setInt(1, userId);
                ResultSet rs = ps.executeQuery();

                if(rs.next()){
                    return rs.getDouble("balance");
                }

            } catch(Exception e){
                e.printStackTrace();
            }
        return 0; // Balance couldn't be fetched
    }

    
    public boolean withdraw(int userId, double amount){
        double balance = getBalance(userId); // Using previous method to get balance
        
        if(balance < amount || amount <= 0){
            return false; // Insufficient Balance
        }
        
        String query = "UPDATE accounts SET balance = balance - ? WHERE user_id = ?";
        try(Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(query))
        {
            ps.setDouble(1, amount);
            ps.setInt(2, userId);

            ps.executeUpdate();
            addTransaction(userId, "Withdraw", amount); // Adding to the Transactino Table
            return true;
            
        } catch(Exception e){
            e.printStackTrace();
        }
        return false;
    }
    
    public boolean withdraw(int userId, int amount){
        return withdraw(userId, (double) amount); // Using or Reusing Previous method to withdraw with double amount
    }

    
    public boolean deposit(int userId, double amount){
        if(amount <= 0){
            return false; // Invalid Amount
        }

        String query = "UPDATE accounts SET balance = balance + ? WHERE user_id = ?";

        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query)) 
            {
                ps.setDouble(1, amount);
                ps.setInt(2, userId);

                ps.executeUpdate();
                addTransaction(userId, "Deposit", amount);
                return true;

            } catch(Exception e){
                e.printStackTrace();
            }
        return false;
    }
    
    public boolean deposit(int userId, int amount){
        return deposit(userId, (double) amount);
    }
    
    public void addTransaction(int userId, String type, double amount){
        String getAccQuery = "SELECT account_id From accounts WHERE user_id = ?";

        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps1 = con.prepareStatement(getAccQuery))
            {
                ps1.setInt(1, userId);
                ResultSet rs = ps1.executeQuery();

                if(rs.next()){
                    int accountId= rs.getInt("account_id");

                    String inserQuery = "INSERT INTO transactions(account_id, type, amount) VALUES(?, ?, ?)";
                    PreparedStatement ps2 = con.prepareStatement(inserQuery);
                    ps2.setInt(1, accountId);
                    ps2.setString(2, type);
                    ps2.setDouble(3, amount);

                    ps2.executeUpdate();
                    
                }

            } catch(Exception e){
                e.printStackTrace();
            }
    }
    
    public boolean transfer(int userId, int amount){

        return false;
    }
    
    public boolean transfer(int userId, double amount){

        return false;
    }



}
