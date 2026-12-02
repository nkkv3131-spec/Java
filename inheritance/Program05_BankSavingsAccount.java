class BankAccount {
    protected double balance;

    BankAccount(double initialBalance) {
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }
        balance = initialBalance;
    }

    void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit must be greater than zero.");
            return;
        }
        balance += amount;
        System.out.printf("Deposited: %.2f | Balance: %.2f%n", amount, balance);
    }

    void withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            System.out.println("Withdrawal declined.");
            return;
        }
        balance -= amount;
        System.out.printf("Withdrawn: %.2f | Balance: %.2f%n", amount, balance);
    }

    double getBalance() {
        return balance;
    }
}

class SavingsAccount extends BankAccount {
    SavingsAccount(double initialBalance) {
        super(initialBalance);
    }

    @Override
    void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be greater than zero.");
        } else if (balance - amount < 100) {
            System.out.println("Withdrawal declined: account balance cannot fall below 100.");
        } else {
            balance -= amount;
            System.out.printf("Withdrawn: %.2f | Balance: %.2f%n", amount, balance);
        }
    }
}

public class Program05_BankSavingsAccount {
    public static void main(String[] args) {
        SavingsAccount account = new SavingsAccount(500);

        account.deposit(100);
        account.withdraw(450);
        account.withdraw(200);
        System.out.printf("Final balance: %.2f%n", account.getBalance());
    }
}