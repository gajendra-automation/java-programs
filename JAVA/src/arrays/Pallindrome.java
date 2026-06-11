package arrays;

import java.util.Scanner;

public class Pallindrome {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the number");
		int a=s.nextInt();
		int rev=0;
		int a1=a;
		while(a>0) {
			int rem=a%10;
			rev=rev*10+rem;
			a=a/10;
		}
		System.out.println(rev);
		System.out.println(a1);
		if(a1==rev) {
			System.out.println("Pallindrome");
		}else {
			System.out.println("Not a pallindrome");
		}
	}
}
