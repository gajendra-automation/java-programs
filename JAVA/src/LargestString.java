import java.util.Scanner;

public class LargestString {

		    public static void main(String[]args){
		        Scanner sc=new Scanner(System.in);
		        System.out.println("Enter the size of the array");
		        int size =sc.nextInt();
		        System.out.println("Enter the strings");
		        String s1[]=new String[size];
		        for(int i=0;i<s1.length;i++){
		            s1[i]=sc.next();
		        }
		        String largest=s1[0];
		        for(int i=0;i<s1.length;i++){
		            if(s1[i].length()>largest.length()){
		                largest=s1[i];
		            }
		        }
		        System.out.println("The largest string in the array is "+ largest);
		        
		    }
			
	}


