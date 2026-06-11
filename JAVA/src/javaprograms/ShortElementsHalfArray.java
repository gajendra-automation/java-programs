package javaprograms;

public class ShortElementsHalfArray {
	public static void main(String[] args) {
		int[]a= {1,2,3,4,5,10,9,8,7,6};
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a.length;j++) {
				if(a.length/2<a.length) {
					if(a[j]>a[i]) {
						int temp=a[j];
						a[j]=a[i];
						a[i]=temp;
					}
				}
			}
		}
		for (int i = 0; i < a.length; i++) {
			System.out.println(a[i]);
		}
	}
}
