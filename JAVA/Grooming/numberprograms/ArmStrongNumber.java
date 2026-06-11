package numberprograms;

public class ArmStrongNumber {
	public static void main(String[]args) {
		int a=370;
		int temp=a;
		int temp1=a;
		int count=0;
		int sum=0;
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
			if(temp1==sum) {
				System.out.println("ArmStrong");
			}else
				System.out.println("Not A ArmStrong number");
		}
	}
}
