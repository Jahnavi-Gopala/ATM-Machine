package atm.services;

import atm.models.Account;

public class ATMService {
    public static void checkBalance(Account account) {
        System.out.println("Current Balance: ₹" + account.getBalance());
    }

    public static void deposit(Account account, double amount) {
        account.deposit(amount);
        System.out.println("Successfully deposited ₹" + amount);
    }

    public static void withdraw(Account account, double amount) {
        if (account.withdraw(amount)) {
            System.out.println("Successfully withdrew ₹" + amount);
        } else {
            System.out.println("Insuffficient balance.");
        }
    }

    public static void transactionHistory(Account account) {
        System.out.println("Transaction History:");
        if (account.getTransactions().isEmpty()) {
            System.out.println("No transactions found.");
        } else {
            for (String t : account.getTransactions()) {
                System.out.println("- " + t);
            }
        }
    }
}
