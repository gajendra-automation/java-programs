package numberprograms;

import java.util.Scanner;

public class EvenAndOddNumbers {
	//By using simple if and else 
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
	    int a=sc.nextInt();
	    if(a%2==0) {
	    	System.out.println("Even number");
	    }else {
	    	System.out.println("Odd number");
	    }
	}
	
}
