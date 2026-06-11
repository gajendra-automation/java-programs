package application;

import java.util.Scanner;

public class Driver {
	public static void maiin(String[]args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("We have six balls Availble choose one");
		int size=sc.nextInt(6);
		System.out.println(size);
	}
}
