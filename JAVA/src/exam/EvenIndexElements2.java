package exam;

public class EvenIndexElements2 {
	public static void main(String[]args) {
		int[]a= {1,2,3,4,5,64,4};
		int[]even=new int[4];
		for(int i=0;i<a.length;i++) {
			if(i%2==0) {
				System.out.println(a[i]);
				even[i]=a[i];
				System.out.println(even[i]);
			}
		}
		/*
		 * for (int i = 0; i < even.length; i++) { System.out.println(even[i]); }
		 */
	}
}
