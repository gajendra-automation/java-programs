package javaprograms;

public class AveragePrice {
public static void main(String[]args) {
	int []a= {10,20,20,10};
	int sum=0; int avg=0;
	for(int i=0;i<a.length;i++) {
		sum=sum+a[i];
		avg=sum/2;
	}
	System.out.println(avg);
}
}
