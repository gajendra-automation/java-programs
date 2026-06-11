package javaprograms;

public class ReverseNumber {
	public static void main(String[] args) {
	int []a= {1,2,3,4,5};
	int []b=new int[a.length];
	for(int j=0;j<a.length;j++) {
	for(int i=a.length-1;i>0;i--) {
		b[j]=a[i];
	}
	}
	for(int i=0;i<b.length;i++) {
		System.out.println(b[i]);
	}
	}
}
