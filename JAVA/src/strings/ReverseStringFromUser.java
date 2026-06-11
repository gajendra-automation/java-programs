package strings;

import java.util.Scanner;

public class ReverseStringFromUser {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the name");
		String s1=sc.next();
		char[]ch=s1.toCharArray();
		String s2="";
		for(int i=s1.length()-1;i>=0;i--) {
			s2+=ch[i];
		}
		System.out.println("Reversed: "+s2);
	}

}
