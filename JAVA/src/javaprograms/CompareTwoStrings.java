package javaprograms;

import java.util.Scanner;

public class CompareTwoStrings {
 public static void main(String[] args) { 
	Scanner s=new Scanner(System.in);
	System.out.println("Enter the first String");
	String s1=s.nextLine();
	System.out.println("Enter the second number");
	String s2=s.nextLine();
	if(s1.compareTo(s2)>0)
	System.out.println("First string is greater than second.");
	else if ( s1.compareTo(s2) < 0 )
	System.out.println("First string is smaller than second.");
	else 
    System.out.println("Both strings are equal.");
}
}
