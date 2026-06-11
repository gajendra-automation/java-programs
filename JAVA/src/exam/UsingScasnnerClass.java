package exam;

import java.util.Scanner;

public class UsingScasnnerClass {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the size of the array a");
		int size=s.nextInt();
		System.out.println("Enter the elements into array a");
		int[]a=new int[size];
		for(int i=0;i<a.length;i++) {
			a[i]=s.nextInt();
		}
		System.out.println("Elements in array a are");
		for(int i=0;i<a.length;i++) {
			System.out.println(a[i]);
		}
		System.out.println("Enter the size of the array");
		int size1=s.nextInt();
		System.out.println("Enter the Elements in Array b");
		int[]b=new int[size1];
		for(int i=0;i<b.length;i++) {
			b[i]=s.nextInt();
		}
		System.out.println("Elements in array b are:");
		for (int i = 0; i < b.length; i++) {
			System.out.println(b[i]);
		}
		int[]c=new int[a.length+b.length];
		for(int i=0;i<a.length;i++) {
			c[i]=a[i];
		}
		for(int i=0;i<b.length;i++) {
			c[a.length+i]=b[i];
		}
		System.out.println("After merging two arrays");
		for (int i = 0; i < c.length; i++) {
			System.out.println(c[i]);
		}
	}
}
