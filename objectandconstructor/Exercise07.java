import java.util.ArrayList;
import java.util.List;

class Account {
    private String accountNumber;
    private String customerName;
    private double balance;

    public Account(String accountNumber, String customerName, double openingBalance) {
        this.accountNumber = accountNumber;
        this.customerName = customerName;
        this.balance = Math.max(0, openingBalance);
    }

    public String getAccountNumber() { return accountNumber; }
    public void deposit(double amount) {
        if (amount > 0) balance += amount;
    }
    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }
    public void display() {
        System.out.println(accountNumber + " | " + customerName + " | Balance: " + balance);
    }
}

class Bank {
    private List<Account> accounts = new ArrayList<Account>();

    public void addAccount(Account account) { accounts.add(account); }
    public boolean removeAccount(String accountNumber) {
        return accounts.removeIf(a -> a.getAccountNumber().equals(accountNumber));
    }
    public Account findAccount(String accountNumber) {
        for (Account account : accounts)
            if (account.getAccountNumber().equals(accountNumber)) return account;
        return null;
    }
    public void deposit(String accountNumber, double amount) {
        Account account = findAccount(accountNumber);
        if (account != null) account.deposit(amount);
    }
    public boolean withdraw(String accountNumber, double amount) {
        Account account = findAccount(accountNumber);
        return account != null && account.withdraw(amount);
    }
}

public class Exercise07 {
    public static void main(String[] args) {
        Bank bank = new Bank();
        bank.addAccount(new Account("A100", "Ravi", 1000));
        bank.deposit("A100", 500);
        bank.withdraw("A100", 200);
        Account account = bank.findAccount("A100");
        if (account != null) account.display();
    }
}
