package arraysprograms;

import java.util.Scanner;

public class EvenAndOddNum {
	public static void main(String[]args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the Number Elements to bestored");
		int size=s.nextInt();
		System.out.println("Enter the Elements to be stored");
		int[]a=new int[size];
		for(int i=0;i<a.length;i++) {
			a[i]=s.nextInt();
		}
		int even[]= new int[0];
		for(int i=0;i<a.length;i++) {
			if(a[i]%2==0) {
				a[i]=even[i];
			
			}
		}
		for(int i=0;i<even.length;i++) {
			System.out.println(even[i]);
		}
		
}
} 