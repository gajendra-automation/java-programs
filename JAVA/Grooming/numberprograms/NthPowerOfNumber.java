package numberprograms;

public class NthPowerOfNumber {
	public static void main(String[]args) {
		int a=4;
		int power=3;
		int res=1;
		while(power>0) {
			res=res*a;
			power--;
		}
		System.out.println(res);
	}
}
