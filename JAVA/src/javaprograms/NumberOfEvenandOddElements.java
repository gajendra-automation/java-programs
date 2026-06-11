package javaprograms;

public class NumberOfEvenandOddElements {
	public static void main(String[]args) {
		int []a= {1,2,5,7,8,6};
		int count=0;
		int count1=0;
		for(int i=0;i<a.length;i++) {
			if(a[i]%2==0) {
				count++;
			}else if(a[i]%2!=0) {
				count1++;
			}
		}
		System.out.println(count);
		System.out.println(count1);
	}
}
