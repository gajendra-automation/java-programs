package javaprograms;

import java.util.Scanner;

public class AddingTwoArrays {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the size of the array a");
		int size=s.nextInt();
		System.out.println("Enter elements into array a");
		int[]a=new int[size];
		for(int i=0;i<a.length;i++) {
			a[i]=s.nextShort();
		}
		System.out.println("Enter the size of the array");
		int size1=s.nextInt();
		System.out.println("Enter the elements into array");
		int[]b=new int[size1];
		for(int i=0;i<b.length;i++) {
			b[i]=s.nextInt();
		}
		int []c=new int[a.length+b.length];
		for(int i=0;i<a.length;i++) {
			c[i]=a[i];
		}
		for(int i=0;i<b.length;i++) {
			c[a.length+i]=b[i];
		}
		for(int i=0;i<c.length;i++) {
			System.out.println(c[i]);
		}
		
	}
}
