package numberprograms;

public class PrimeNumber {
	public static void main(String[]args) {
		int n=6;
		int i=2;
		int count=0;
		while(i<=n/2) {
			if(n%i==0) {
				count++;
				break;
			}
			i++;
		}
		if(count==0) {
			System.out.println("PrimeNumber");
		}else {
			System.out.println("Not a primeNumber");
		}
	}
}
