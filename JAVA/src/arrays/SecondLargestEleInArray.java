package arrays;

import java.util.Scanner;

public class SecondLargestEleInArray {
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
		int largest1=a[0];
		int largest2=a[1];
		for(int i=1;i<a.length;i++) {
			if(a[i]>largest1) {
				largest2=largest1;
				largest1=a[i];
			}
			else if(a[i]>largest2) {
				largest2=a[i];
			}
		}
		System.out.println("Second Largest element in the array is: "+largest2);
		
	}
}
