package arrays;

import java.util.Scanner;

public class LargestElementInArray {
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of the array");
		int size=sc.nextInt();
		System.out.println("Enter the elements to be stored");
		int[]a=new int[size];
		for(int i=0;i<a.length;i++) {
			a[i]=sc.nextInt();
		}
		System.out.println("The Elements are:");
		for(int i=0;i<a.length;i++) {
			System.out.println(a[i]);
		}
		int largest=a[0];
		for(int i=0;i<a.length;i++) {
			if(a[i]>largest) {
				largest=a[i];
			}
		}
		System.out.println("The largest element is " +largest);
	}
}
