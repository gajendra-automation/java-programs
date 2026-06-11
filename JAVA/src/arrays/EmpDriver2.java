package arrays;

import java.util.Scanner;

public class EmpDriver2 {
	public static void main(String[]args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the size of the Employee");
		int size=s.nextInt();
		Employee[] emp=new Employee[size];
		System.out.println("Enter the no of employees");
		int no=s.nextInt();
		for(int i=0;i<no;i++) {
			System.out.println("Enter the name of the employee ");
			s.nextLine();
			String name=s.nextLine();
			System.out.println("Enter the Salary of the employee");
			double sal=s.nextDouble();
			emp[i]=new Employee(name,sal);
			System.out.println(name+" is created");
			System.out.println("===============================");
		}
	}
}
