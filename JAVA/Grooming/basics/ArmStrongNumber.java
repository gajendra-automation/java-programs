package basics;

public class ArmStrongNumber {
	public static void main(String[]args) {
		int a=370;
		int temp=a;
		int count=0;
		int sum=0;
		int temp1=a;
		while(a>0) {
			a=a/10;
			count++;
		}
		while(temp>0) {
			int mul=1;
			int rem=temp%10;
			int i=count;
			while(i>0) {
				mul=mul*rem;
				i--;
			}
			sum=sum+mul;
			temp=temp/10;
		}
			if(sum==temp1) {
				System.out.println("ArmStrongNumber");
			}else {
				System.out.println("Not a Armstrong number");
			}
		
	}
}