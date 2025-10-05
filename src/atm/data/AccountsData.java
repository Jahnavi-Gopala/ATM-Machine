package atm.data;

import atm.models.Account;
import java.util.ArrayList;
import java.util.List;

public class AccountsData {
    private static List<Account> accounts = new ArrayList<>();

    static {
        accounts.add(new Account("Ravi", 1234, 5000));
        accounts.add(new Account("Priya", 2345, 7000));
        accounts.add(new Account("Suresh", 3456, 10000));
        accounts.add(new Account("Anita", 4567, 3000));
        accounts.add(new Account("Kiran", 5678, 8500));
        accounts.add(new Account("Meena", 6789, 12000));
        accounts.add(new Account("Vamsi", 7890, 4500));
        accounts.add(new Account("Rohit", 8901, 6000));
        accounts.add(new Account("Sonia", 9012, 9000));
        accounts.add(new Account("Neha", 1122, 11000));
    }

    public static List<Account> getAccounts() {
        return accounts;
    }
}
