package javaprograms;

public class SumOfElements {
	public static void main(String[]args) {
		int []a= {1,2,3,4,5,6};
		int evensum=0;
		int oddsum=0;
		for(int i=0;i<a.length;i++) {
			if(a[i]%2==0)
				evensum=evensum+a[i];
		}
		for(int i=0;i<a.length;i++) {
		if(a[i]%2!=0)
			oddsum=oddsum+a[i];
		}
		System.out.println("evensum "+evensum);
		System.out.println("oddsum "+oddsum);
	}
}
