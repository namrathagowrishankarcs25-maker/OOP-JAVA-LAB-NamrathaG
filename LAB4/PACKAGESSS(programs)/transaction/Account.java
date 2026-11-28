package transaction;
public class Account{
public int accno;
public double balance;
public Account(int accno,double balance){
this.accno=accno;
this.balance=balance;
}
public void deposit(double amounts){
System.out.println("\nAmount Deposited: "+amounts);
balance+=amounts;
System.out.println("\nBalance after deposit: "+balance);
}
public void withdrawal(double amount){
if(balance<amount){
System.out.println("\n\nInsufficient balance Broky!");
}
else{
System.out.println("\nAmount Withdrawn: "+amount);
balance-=amount;
System.out.println("\nAmount after withdrawing: "+balance);
}
}}