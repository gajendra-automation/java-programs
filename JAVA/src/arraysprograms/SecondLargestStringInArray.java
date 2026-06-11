package arraysprograms;

import java.util.Scanner;

public class SecondLargestStringInArray {
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of the array");
		int size=sc.nextInt();
		System.out.println("Enter "+size+" elements");
		String[] s=new String[size];
		for(int i=0;i<s.length;i++) {
			s[i]=sc.next();
		}
		System.out.println("The elements are");
		for(int i=0;i<s.length;i++) {
			System.out.println(s[i]);
		}
		String large1=s[0];
		String large2=s[1];
		for(int i=0;i<s.length;i++) {
			if(s[i].length()>large1.length()) {
				large2=large1;
				large1=s[i];
			}else if(s[i].length()>large2.length()) {
				large2=s[i];
			}
		}
		System.out.println("The Second Largest Element is "+large2);
	}
}
