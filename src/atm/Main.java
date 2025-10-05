package atm;

import atm.models.Account;
import atm.services.AuthService;
import atm.services.ATMService;
import atm.utils.InputUtil;

public class Main {
    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== ATM Machine =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Transaction History");
            System.out.println("5. Exit");

            int choice = InputUtil.readInt("Enter your choice: ");

            if (choice == 5) {
                System.out.println("Thank you for using ATM. Goodbye!");
                break;
            }

            String name = InputUtil.readString("Enter Name: ");
            int pin = InputUtil.readInt("Enter PIN: ");
            Account account = AuthService.authenticate(name, pin);

            if (account == null) {
                System.out.println("Invalid name or PIN.");
                continue;
            }

            switch (choice) {
                case 1:
                    ATMService.checkBalance(account);
                    break;
                case 2:
                    double depositAmount = InputUtil.readDouble("Enter amount to deposit: ");
                    ATMService.deposit(account, depositAmount);
                    break;
                case 3:
                    double withdrawAmount = InputUtil.readDouble("Enter amount to withdraw: ");
                    ATMService.withdraw(account, withdrawAmount);
                    break;
                case 4:
                    ATMService.transactionHistory(account);
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
