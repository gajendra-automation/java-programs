package exam;

public class EvenIndexElements {
	public static void main(String[]args) {
		int[]a= even();
		for (int i = 0; i < a.length; i++) {
			if(i%2==0) {
				System.out.println(a[i]);
			}
		}
	}
	public static int[] even() {
		int[]a= {1,2,3,4,5};
		return a;
	}
}
