package numberprograms;

import java.util.Scanner;

public class Bubblesort {
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of the array");{
			int size=sc.nextInt();
			System.out.println("Enter the elements to be stored");
			int[]a=new int[size];
			for(int i=0;i<a.length;i++) {
				a[i]=sc.nextInt();
			}
			System.out.println("Elements before sorted");
			for (int i = 0; i < a.length; i++) {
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
			System.out.println("Elements after sorted");
			for(int i=0;i<a.length;i++) {
				System.out.println(a[i]);
			}
		}
	}
}
