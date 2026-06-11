package arrays;

public class ReverseNumber {
	public static void main(String[] args) {
	int a=65465;
	int rev=0;
	int a1=a;
	while(a>0) {
		int rem=a%10;
		rev=rev*10+rem;
		a=a/10;
	}
	System.out.println("rev ="+ rev);
	}
}
