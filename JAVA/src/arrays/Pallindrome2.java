package arrays;

public class Pallindrome2 {

	public static void main(String[]args) {
		String s="madam madam";
		String rev="";
		
		for(int i=s.length()-1;i>=0;i--) {
			rev=rev+s.charAt(i);
		}
		
		if(s.equals(rev)) {
			System.out.println("Pallindrome");
		}else {
			System.out.println("Not a pllindrome");
		}
	}
}
