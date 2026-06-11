package inheritance;

import java.util.Scanner;

public class UserAccess {
public static void mian(String[]args) {
	
	Scanner s=new Scanner(System.in);
	System.out.println("Please enter your account number");
	int acno=s.nextInt();
	UserDetails a = new UserDetails(990,"Dava Gajendra",90000,"SBI00021");
	if(acno==990) {
		a.userAccountDetails();
		System.out.println("Enter YES if you want to deposit");
		String y=s.next();
		if(y.contains("YES")) {
			System.out.println("Enter the amount to be Deposit");
			long l=s.nextLong();
			a.deposit(l);
		}
			
			
			System.out.println("Enter YES if you want withdraw amount");
			String w=s.next();
			if(w.contains("YES")) {
				System.out.println("Enter the amount to be Withdraw");
				long l=s.nextLong();
				a.withdraw(l);
			}
	}
	else {
		System.out.println("Entered account number is wrong please check");
		System.out.println("Enter valid account number....!");
	}


}
}
