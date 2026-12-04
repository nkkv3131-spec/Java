abstract class BankAccount {
    protected double balance;

    BankAccount(double openingBalance) {
        if (openingBalance < 0) {
            throw new IllegalArgumentException("Opening balance cannot be negative.");
        }
        balance = openingBalance;
    }

    abstract void deposit(double amount);
    abstract void withdraw(double amount);

    void displayBalance() {
        System.out.printf("Current balance: $%.2f%n", balance);
    }
}

class SavingsAccount extends BankAccount {
    private static final double MINIMUM_BALANCE = 100.0;

    SavingsAccount(double openingBalance) {
        super(openingBalance);
    }

    @Override
    void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit must be positive.");
            return;
        }
        balance += amount;
        System.out.printf("Savings deposit: $%.2f%n", amount);
    }

    @Override
    void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal must be positive.");
        } else if (balance - amount < MINIMUM_BALANCE) {
            System.out.println("Withdrawal denied: $100 minimum balance required.");
        } else {
            balance -= amount;
            System.out.printf("Savings withdrawal: $%.2f%n", amount);
        }
    }
}

class CurrentAccount extends BankAccount {
    private static final double OVERDRAFT_LIMIT = 500.0;

    CurrentAccount(double openingBalance) {
        super(openingBalance);
    }

    @Override
    void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit must be positive.");
            return;
        }
        balance += amount;
        System.out.printf("Current-account deposit: $%.2f%n", amount);
    }

    @Override
    void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal must be positive.");
        } else if (balance - amount < -OVERDRAFT_LIMIT) {
            System.out.println("Withdrawal denied: overdraft limit exceeded.");
        } else {
            balance -= amount;
            System.out.printf("Current-account withdrawal: $%.2f%n", amount);
        }
    }
}

public class Program03_BankAccounts {
    public static void main(String[] args) {
        BankAccount savings = new SavingsAccount(500);
        savings.deposit(200);
        savings.withdraw(150);
        savings.displayBalance();

        System.out.println();

        BankAccount current = new CurrentAccount(300);
        current.deposit(100);
        current.withdraw(600);
        current.displayBalance();
    }
}
