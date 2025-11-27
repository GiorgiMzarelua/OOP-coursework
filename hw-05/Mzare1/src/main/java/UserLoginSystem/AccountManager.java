package UserLoginSystem;

import java.util.HashMap;
import java.util.Map;

public class AccountManager {
    Map<String, String> accounts;
    public AccountManager() {
        accounts = new HashMap<>();
        accounts.put("Molly", "FloPup");
        accounts.put("Patrick", "1234");
    }

    public boolean validLogin(String username, String password) {
        return accounts.containsKey(username) && accounts.get(username).equals(password);
    }


    public boolean createAccount(String username, String password) {
        if (accounts.containsKey(username)) return false;
        accounts.put(username, password);
        return true;
    }
}


