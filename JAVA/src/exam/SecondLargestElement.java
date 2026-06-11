package exam;

public class SecondLargestElement {
 public static void main(String[] args) {
	 int []a= {1,5,686,65553,5355,6};
	 int l1=a[0];
	 int l2=a[1];
	 for(int i=0;i<a.length;i++) {
		 if(a[i]>l1) {
			 l1=l1;
			 l1=a[i];
		 }else if(a[i]>l2) {
			 l2=a[i];
		 }
	 }
	 System.out.println(l2);
}
}
