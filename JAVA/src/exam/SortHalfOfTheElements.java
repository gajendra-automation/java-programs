package exam;

public class SortHalfOfTheElements {
	public static void main(String[] args) {
		int[]a= {10,60,50,41,50,60,76,30,10,20};
		for(int i=5;i<a.length;i++) {
			for(int j=5;j<a.length;j++) {
				if(a[j]>a[i]) {
					int temp=a[j];
					a[j]=a[i];
					a[i]=temp;
				}
			}
		}
		for(int i=0;i<a.length;i++) {
			System.out.println(a[i]);
		}
	}
}
