package Banking_System;

import java.util.*;

public class UserService {

    Map<String, String> userData = new HashMap<>();
    
    public UserService() {
        userData.put("admin", "admin");
    }

    public boolean login(String username, String password){
        return userData.containsKey(username) && userData.get(username).equals(password);
    }
    
    public boolean register(String username, String password){
        if(userData.containsKey(username)){
            return false; // Username already exists
        }
        else{
            userData.put(username, password);
            return true; // Registered Successfully
        }
    }
}
