package arrays;

public class LargestNumberInArray {
	public static void main(String []args) {
		int []a= {10,20,50,50};
		int large=a[0];
		for(int i=1;i<a.length;i++) {
			if(a[i]>large) {
				large=a[i];
			}
		}
		System.out.println(large);
	}
}
