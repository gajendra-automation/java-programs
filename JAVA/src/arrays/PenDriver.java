package arrays;

import java.util.Arrays;
import java.util.Scanner;

public class PenDriver {
	public static void main(String[]args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the no of pens to be created");
		int size=s.nextInt();
		System.out.println("Enter number of pens to be stored");
		Pen[] p=new Pen[size];
		int no=s.nextInt();
		for(int i=0;i<no;i++) {
			System.out.println("Enter the Pen Id");
			int pid=s.nextInt();
			System.out.println("Enter the Pen name");
			String name=s.next();
			System.out.println("Enter the price of the pen");
			double price=s.nextDouble();
			p[i]=new Pen(pid,name,price);
			System.out.println(name+ " is created");
			System.out.println();
		}
		Arrays.sort(p);
		System.out.println("sorting based on product ID ");
		for (int i = 0; i < p.length; i++) {
			System.out.println(p[i]);
		}
	}
}
