package inheritance;

import java.util.Scanner;

public class AcDriver {
	public static void main(String[]args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter Your account number");
		int acno=s.nextInt();
		Account a=new Account(101,"Gajendra Dava",0,"SBIOO1");
		if(acno==101) {
		
		a.display();	
		}else
		{
			System.out.println("Invalid Account Number");
			System.out.println("Please Enter valid Account Number...!!");
		}
		if(acno==101) {
		System.out.println();
		System.out.println("Enter YES if you want to Deposit amount");
		String y=s.next();
		if(y.contains("YES")) {
			System.out.println("Enter the amount to be Deposit");
			long l=s.nextLong();
			
			a.deposit(l);
		}
		System.out.println();
		System.out.println("Enter YES if you want withdraw amount");
		String w=s.next();
		if(w.contains("YES")) {
			System.out.println("Enter the amount to be Withdraw");
			long l=s.nextLong();
			a.withdraw(l);
		}
		}
	}
}
