package sortingalgorithms;

import java.util.Scanner;

public class BubbleSort {
	public static void main(String[]args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the size of the array");
		int size=s.nextInt();
		System.out.println("Enter the elements to be stored");
		int []a=new int[size];
		for(int i=0;i<a.length;i++) {
			a[i]=s.nextInt();
		}
		System.out.println("Elements are: ");
		for(int i=0;i<a.length;i++) {
			System.out.println(a[i]);
		}
		for(int i=0;i<a.length-1;i++) {
			for(int j=0;j<a.length-1-i;j++) {
				if(a[j]>a[j+1]) {
					int temp=a[j];
					a[j]=a[j+1];
					a[j+1]=temp;
				}
			}
		}
		System.out.println("Elements after sorting");
		for(int i=0;i<a.length;i++) {
			System.out.println(a[i]);
		}
	}
}
