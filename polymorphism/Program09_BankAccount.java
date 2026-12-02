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
            System.out.println("Deposit amount must be positive.");
            return;
        }
        balance += amount;
        System.out.printf("Deposited %.2f. Balance: %.2f%n", amount, balance);
    }

    void withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            System.out.println("Withdrawal declined.");
            return;
        }
        balance -= amount;
        System.out.printf("Withdrawn %.2f. Balance: %.2f%n", amount, balance);
    }
}

class SavingsAccount extends BankAccount {
    private static final double WITHDRAWAL_LIMIT = 500.0;

    SavingsAccount(double initialBalance) {
        super(initialBalance);
    }

    @Override
    void withdraw(double amount) {
        if (amount <= 0 || amount > WITHDRAWAL_LIMIT || amount > balance) {
            System.out.println("Savings withdrawal declined (maximum 500 per transaction).");
            return;
        }
        balance -= amount;
        System.out.printf("Savings withdrawal: %.2f. Balance: %.2f%n", amount, balance);
    }
}

class CheckingAccount extends BankAccount {
    private static final double WITHDRAWAL_LIMIT = 1000.0;
    private static final double WITHDRAWAL_FEE = 2.0;

    CheckingAccount(double initialBalance) {
        super(initialBalance);
    }

    @Override
    void withdraw(double amount) {
        double total = amount + WITHDRAWAL_FEE;
        if (amount <= 0 || amount > WITHDRAWAL_LIMIT || total > balance) {
            System.out.println("Checking withdrawal declined (maximum 1000 plus 2 fee).");
            return;
        }
        balance -= total;
        System.out.printf("Checking withdrawal: %.2f, fee: %.2f. Balance: %.2f%n",
            amount, WITHDRAWAL_FEE, balance);
    }
}

public class Program09_BankAccount {
    public static void main(String[] args) {
        SavingsAccount savings = new SavingsAccount(2000);
        CheckingAccount checking = new CheckingAccount(2000);

        savings.deposit(300);
        savings.withdraw(400);
        savings.withdraw(700);

        checking.deposit(300);
        checking.withdraw(400);
        checking.withdraw(1200);
    }
}