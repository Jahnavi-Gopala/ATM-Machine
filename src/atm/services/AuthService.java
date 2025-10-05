package atm.services;

import atm.models.Account;
import atm.data.AccountsData;

public class AuthService {
    public static Account authenticate(String name, int pin) {
        for (Account acc : AccountsData.getAccounts()) {
            if (acc.getName().equalsIgnoreCase(name) && acc.getPin() == pin) {
                return acc;
            }
        }
        return null; // invalid credentials
    }
}
