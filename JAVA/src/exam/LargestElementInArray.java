package exam;

public class LargestElementInArray {
	public static void main(String[] args) {
		int []a= {1,5,686,65553,5355,6};
		int big=a[0];
		for(int i=0;i<a.length;i++) {
			if(a[i]<big) {
				big=a[i];
			}
		}
		System.out.println(big);
	}
	
}
