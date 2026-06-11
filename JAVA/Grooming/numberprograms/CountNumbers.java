package numberprograms;

public class CountNumbers {
	public static void main(String[]args) {
		int a=454525475;
		int count=0;
		while(a>0) {
			count++;
			a=a/10;
		}
		System.out.println(count);
	}
}



