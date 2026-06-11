package numberprograms;

public class SpecialTwoDigitNumber {
	public static void main(String[]args) {
		int num=59;
		boolean b=specialTwoDigit(num);
		if(b) {
			System.out.println("Special two digit number");
		}else {
			System.out.println("Not a special two digit number");
		}
}
	public static boolean specialTwoDigit(int a) {
		int x=a%10;
		int y=a/10;
		int sum=x+y+x*y;
		if(sum==a)
			return true;
		else
			return false;
	}
}