package numberprograms;

public class PrimeNumber2 {
		public static void main(String[] args) {
			int i=2;
			int a=5;
			int count=0;
			while(i<=a/2) {
				if(a%2==0) {
					count++;
					break;
				}
				i++;
			}
			if(count==0) {
				System.out.println("primenum");
			}else {
				System.out.println("not a primenum");
			}
		}
}
