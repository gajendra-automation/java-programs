package javaprograms;

import java.util.Scanner;

public class LinearSearch {
	public static void main(String[]args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the size of the array");
		int size=s.nextInt();
		System.out.println("Enter the elements");
		int []a=new int[size];
		for(int i=0;i<a.length;i++) {
			a[i]=s.nextInt();
		}
		System.out.println("Enter the key value");
		int key=s.nextInt();
		int count=0;
		for(int i=0;i<a.length;i++) {
			if(key==a[i]) {
				count++;
			}
		}
		if(count==1) {
			System.out.println("Key is found");
		}else {
			System.out.println("Key is not found");
		}
		
	}
}
