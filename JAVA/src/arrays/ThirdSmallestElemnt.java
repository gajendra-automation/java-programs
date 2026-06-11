package arrays;

public class ThirdSmallestElemnt {
	public static void main(String[]args) {
		int []a= {51,57,3,774,58,4};
		int s1=a[0];
		int s2=a[1];
		int s3=a[3];
		for(int i=0;i<a.length;i++) {
			if(a[i]<s1) {
				s2=s1;
				s1=a[i];
			}else if(a[i]<s2) {
				s2=a[i];
			}else if(a[i]<s3) {
				s3=a[i];
			}
		}
		System.out.println(s3);
	}
}
