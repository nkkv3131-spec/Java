import java.util.*;
interface Account { void deposit(double a); void withdraw(double a); double calculateInterest(); void viewBalance(); }
class SavingsAccount implements Account {
String id; double balance,rate;
SavingsAccount(String id,double b,double r){this.id=id;balance=b;rate=r;}
public void deposit(double a){if(a<=0)throw new IllegalArgumentException("Invalid deposit");balance+=a;}
public void withdraw(double a){if(a<=0||a>balance)throw new IllegalArgumentException("Insufficient funds");balance-=a;}
public double calculateInterest(){return balance*rate/100;}
public void viewBalance(){System.out.printf("Savings %s balance: %.2f%n",id,balance);}
public void addInterest(){balance+=calculateInterest();}
}
class CurrentAccount implements Account {
String id; double balance,limit;
CurrentAccount(String id,double b,double l){this.id=id;balance=b;limit=l;}
public void deposit(double a){if(a<=0)throw new IllegalArgumentException("Invalid deposit");balance+=a;}
public void withdraw(double a){if(a<=0||a>balance+limit)throw new IllegalArgumentException("Overdraft limit exceeded");balance-=a;}
public double calculateInterest(){return 0;}
public void viewBalance(){System.out.printf("Current %s balance: %.2f%n",id,balance);}
public double getOverdraftLimit(){return limit;}
}
class Bank { List<Account> accounts=new ArrayList<>(); void addAccount(Account a){accounts.add(a);} void showAccounts(){for(Account a:accounts)a.viewBalance();} }
public class Exercise04 { public static void main(String[] x){
Bank b=new Bank(); SavingsAccount s=new SavingsAccount("SA101",1000,4); CurrentAccount c=new CurrentAccount("CA201",2000,500);
b.addAccount(s);b.addAccount(c);s.deposit(250);s.withdraw(100);c.withdraw(2200);b.showAccounts();
System.out.printf("Savings interest: %.2f%n",s.calculateInterest());System.out.println("Overdraft limit: "+c.getOverdraftLimit());} }
