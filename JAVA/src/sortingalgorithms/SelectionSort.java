package sortingalgorithms;

import java.util.Scanner;

public class SelectionSort {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the size of the array");
		int size=s.nextInt();
		System.out.println("Enter the elements to be stored");
		int[]a=new int[size];
		for (int i = 0; i < a.length; i++) {
			a[i]=s.nextInt();
		}
		System.out.println("Elements are");
		for(int i=0;i<a.length;i++) {
			System.out.println(a[i]);
		}
		for(int i=0;i<a.length-1;i++) {
			int pos=i;
			for(int j=i+1;j<a.length;j++) {
				if(a[pos]>a[j]) {
					pos=j;
				}
			}
			if(pos!=i) {
				int temp=a[pos];
				a[pos]=a[i];
				a[i]=temp;
			}
		}
		System.out.println("Elements after sorted");
		for(int i=0;i<a.length;i++) {
			System.out.println(a[i]);
		}
	}
}
