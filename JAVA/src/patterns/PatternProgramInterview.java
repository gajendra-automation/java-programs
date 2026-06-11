package patterns;

import java.util.Scanner;

public class PatternProgramInterview {

	    public static void main(String[] args) {
	        Scanner s = new Scanner(System.in);
	        
	        // Take input
	        System.out.println("Enter a number:");
	        int n = s.nextInt();
	        
	        // Generate pattern
	        for (int i = 1; i <= n; i++) {
	            // Print numbers from 1 to i
	            for (int j = 1; j <= i; j++) {
	                System.out.print(j);
	            }
	            // Append '1' at the end if i > 1
	            if (i > 1) {
	                System.out.print("1");
	            }
	            System.out.println(); // Move to the next line
	        }

	        s.close(); // Close scanner
	    }
	}
