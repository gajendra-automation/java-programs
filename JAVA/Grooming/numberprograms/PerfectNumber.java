package numberprograms;

public class PerfectNumber {
	public static void main(String[]args) {
		int num=28;
	boolean b=perfectNum(num);
	if(b) {
		System.out.println("perfect number");	
	}else {
		System.out.println("Not a perfect number");
	}
	}
	public static boolean perfectNum(int a) {
		int sum=0;
		for(int i=1;i<=a/2;i++) {
			if(a%i==0) {
				sum=sum+i;
			}
		}
	
		if(sum==a)
			return true;
		else
			return false;
	
}
}
