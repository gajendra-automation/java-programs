package javaprograms;

import java.util.Scanner;

public class ZigZag {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the size of the array a");
		int size=s.nextInt();
		System.out.println("Enter elements into array a");
		int[]a=new int[size];
		for(int i=0;i<a.length;i++) {
			a[i]=s.nextShort();
		}
		System.out.println("Enter the size of the array");
		int size1=s.nextInt();
		System.out.println("Enter the elements into array");
		int[]b=new int[size1];
		for(int i=0;i<b.length;i++) {
			b[i]=s.nextInt();
		}
		int i=0;
		int j=0;
		int []c=new int[a.length+b.length];
		while(i<a.length && i<b.length) {
			c[j]=a[i];
			j++;
			c[j]=b[i];
			i++;
			j++;
		}
		while(i<a.length) {
			c[j]=a[i];
			i++;
			j++;
		}
		while(i<b.length) {
			c[j]=b[i];
			i++;
			j++;
		}
		for (int k= 0; k < c.length; k++) {
			System.out.println(c[k]);
		}
}
}
