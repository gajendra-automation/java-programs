package javaprograms;

public class EvenandOddElements {
	 public static void main(String[] args) {
		int []a= {1,2,5,7,5};
		System.out.println("The Even elements are");
		for(int i=0;i<a.length;i++) {
			if(a[i]%2==0) {
				System.out.println(a[i]);
			}
		}
		System.out.println("The odd elements are");
		for(int i=0;i<a.length;i++) {
			if(a[i]%2!=0) {
				System.out.println(a[i]);
			}
		}
	}
}
