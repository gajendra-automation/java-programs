package arrays;

public class DuplicateNumber {
	public static void main(String[]args) {
		int []a= {61,10,25,61,74,15,61};
		for(int i=0;i<a.length;i++) {
			for(int j=i+1;j<a.length;j++) {
				if(a[i]==a[j]) {
					System.out.println(a[j]);
				}
			}
		}
	}
}
