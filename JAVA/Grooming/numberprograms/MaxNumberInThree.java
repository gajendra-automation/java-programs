package numberprograms;

public class MaxNumberInThree {
	public static void main(String[]args) {
		int a=1;
		int b=25;
		int c=10;
		int big=a;
		if(b>big) {
			big=b;
		}else if(c>big) {
			big=c;
		}
		System.out.println(big);
	}
	
}
