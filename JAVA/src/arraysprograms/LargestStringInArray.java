package arraysprograms;

import java.util.Scanner;

public class LargestStringInArray {
		public static void main(String[]args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the number elements to be stored");
    int size=sc.nextInt();
    System.out.println("Enter "+size+" elements");
    String[] s1=new String[size];
    for(int i=0;i<s1.length;i++) {
    	s1[i]=sc.next();
    }
    System.out.println("The elements are: ");
    for(int i=0;i<s1.length;i++) {
    	System.out.println(s1[i]);
    }
    System.out.println("The largest element in the array is");
    String large=s1[0];
    for(int i=0;i<s1.length;i++) {
    	if(s1[i].length()>large.length()) {
    		large=s1[i];
    		
    	}
    }
    System.out.println(large);
    	
		}
}
