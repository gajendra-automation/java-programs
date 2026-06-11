package arraysprograms;

import java.util.Scanner;

public class LargestNumberInArray {
	public static void main(String[]args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the size of the Array");
		int size=s.nextInt();
		System.out.println("Enter the elements to be stored");
		int []a=new int[size];
		for(int i=0;i<a.length;i++) {
			a[i]=s.nextInt();
		}
		System.out.println("The elements are: ");
		for(int i=0;i<a.length;i++){
			System.out.println(a[i]);
		}
		int big=a[0];
		for(int i=0;i<a.length;i++) {
			if(a[i]>big) {
				big=a[i];
			}
		}
		System.out.println("The biggest element in the array is: "+big);
	}
}
