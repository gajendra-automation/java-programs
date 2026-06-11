package numberprograms;

public class StrongNumber {
	public static void main(String[]args) {
		int a=145;
		int sum=0;
		int temp=a;
		while(a>0) {
			int last=a%10;
			sum=sum+factorial(last);
			a=a/10;
		}
		if(sum==temp) {
			System.out.println("Strong number");
		}else {
			System.out.println("Not a StrongNumber");
		}
	}
	public static int  factorial(int num) {
		int fact=1;
		while(num>0) {
		fact=fact*num;
		num--;
		}
		return fact; 
		
	}
	
}
