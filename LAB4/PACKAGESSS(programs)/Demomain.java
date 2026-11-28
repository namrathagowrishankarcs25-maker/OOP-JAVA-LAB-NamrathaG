import transaction.Account;
import reports.Rep;
public class Demomain{
public static void main(String args[]){
Account a =new Account(101,80000.0);
a.deposit(55000.0);
a.withdrawal(100000.0);
a.withdrawal(25000.0);
Rep r=new Rep();
r.GenerateReport(a);
System.out.println("\nNAME: Namratha G\tUSN:1WN25CS142");
}}
