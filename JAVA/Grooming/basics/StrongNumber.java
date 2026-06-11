package basics;

public class StrongNumber {
	public static void main(String[] args) {
		int a=145;
		int temp=a;
		int sum=0;
		while(a>0) {
			int rem=a%10;
			sum=sum+factorial(rem);
			a=a/10;
		}
		if(sum==temp) {
			System.out.println("Strong");
		}
	}
	public static int factorial(int num) {
		int fact=1;
		while(num>0) {
			fact=fact*num;
			num--;
		}
		return fact;
		
	}
}
