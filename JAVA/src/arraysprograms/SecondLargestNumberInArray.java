package arraysprograms;

import java.util.Scanner;

public class SecondLargestNumberInArray {
	public static void main(String[]args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the size of the array");
		int size=s.nextInt();
		System.out.println("Enter "+size+" Elements");
		int []a=new int[size];
		for(int i=0;i<a.length;i++) {
			a[i]=s.nextInt();
		}
		System.out.println("The elements are:");
		for(int i=0;i<a.length;i++) {
			System.out.println(a[i]);
		}
		int large1=a[0];
		int large2=a[1];
		for(int i=1;i<a.length;i++) {
			if(a[i]>large1) {
				large2=large1;
				large1=a[i];
				
			}else if(a[i]>large2) {
				large2=a[i];
			}	
		}
		System.out.println("The second largest number in Array is "+large2);
	}
}
