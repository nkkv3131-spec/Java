class BankAccount {
    private String accountNumber;
    private double balance;
    public BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber; setBalance(balance);
    }
    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }
    public double getBalance() { return balance; }
    public void setBalance(double balance) {
        if (balance < 0) throw new IllegalArgumentException("Balance cannot be negative.");
        this.balance = balance;
    }
}
public class Exercise02 {
    public static void main(String[] args) {
        BankAccount a = new BankAccount("BA1001", 5000);
        System.out.println(a.getAccountNumber() + " | " + a.getBalance());
        a.setAccountNumber("BA2002"); a.setBalance(7500.50);
        System.out.println(a.getAccountNumber() + " | " + a.getBalance());
    }
}
