package javaprograms;

public class DescendingOrder {
	public static void main(String[] args) {
		int[]a= {12,54,25,65,32,656};
		for(int i=0;i<a.length;i++) {
			for(int j=i+1;j<a.length;j++) {
				if(a[j]>a[i]) {
					int temp=a[i];
					a[i]=a[j];
					a[j]=temp;
				}
			}
		}
		for(int j=0;j<a.length;j++) {
			System.out.println(a[j]);
		}
	}
}
