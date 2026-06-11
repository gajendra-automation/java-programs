package exam;

public class SelectionSort {
	public static void main(String[] args) {
		int[]a= {10,2,34,54};
		for(int i=0;i<a.length-1;i++) {
			int pos=i;
			for(int j=i+1;j<a.length-i-1;j++) {
				if(a[pos]>a[j]) {
					pos=j;
				}
			}
			if(pos!=i) {
				int temp=a[pos];
				a[pos]=a[i];
				a[i]=temp;
			}
		}
		for (int i = 0; i < a.length; i++) {
			System.out.println(a[i]);
		}
	}
}