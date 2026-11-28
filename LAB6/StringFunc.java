import java.util.Scanner;
public class StringFunc{
public static void main(String[]args){
Scanner sc=new Scanner(System.in);
System.out.println("Enter the email id: ");
String email=sc.nextLine();
System.out.println("Length: "+email.length());
int pos=email.indexOf('@');
String username=email.substring(0,pos);
String domain=email.substring(pos+1);
System.out.println("\nUsername: "+username+"\nDomain:"+domain);
if(domain.equalsIgnoreCase("bmsce.ac.in")){
System.out.println("Email verified");
}else{System.out.println("Email not verified");}
email=email.toLowerCase();
System.out.println("Lower Case email: "+email);
System.out.println("Enter a prefix to check: ");
String prefix=sc.nextLine();
System.out.println("prefix exists:"+email.startsWith(prefix));
System.out.println("Ends with domain :"+email.endsWith("bmsce.ac.in"));
email=email.replace("bmsce.ac.in","cse.bmsce.ac.in");
System.out.println("Updated email: "+email);
System.out.println("Enter a sequence to check: ");
String seq=sc.nextLine();
System.out.println("Sequence "+seq+"exists:"+email.contains(seq));
System.out.println("Trimmed email: "+email.trim());
System.out.println("Enter a second email: ");
String email2=sc.nextLine();
System.out.println("Emails are identical: "+email.equalsIgnoreCase(email2));
sc.close();
System.out.println("\nNAME: Namratha\tUSN:1WN25CS142");

}
}

