package inheritance;

import java.util.Arrays;
import java.util.Scanner;

import arrays.Employee;

public class Driver {
	public static void main(String[] args) {
		Scanner s= new Scanner(System.in);
		System.out.println("Enter the number of laptops ");
		int size=s.nextInt();
		Laptop[] l=new Laptop[size];
		System.out.println("Enter the no of Laptops to be stored");
		int no=s.nextInt();
		for(int i=0;i<no;i++) {
			System.out.println("Enter the brand name of the laptop ");
			s.nextLine();
			String brand=s.nextLine();
			System.out.println("Enter the Processor  of the Laptop");
			s.nextLine();
			String processor=s.nextLine();
			System.out.println("Enter the ram size of the Laptop");
			 String ram=s.next();
			System.out.println("Enter the price of the Laptop");
			double price=s.nextDouble();
			l[i]=new Laptop(brand,processor,ram,price);
			System.out.println(brand +" Laptop is created");
			System.out.println("===============================");
		}
		System.out.println("Sorting the Elements based on price");
		Arrays.sort(l);
		for (int i = 0; i < l.length; i++) {
			System.out.println(l[i]);
		}

	}
}
