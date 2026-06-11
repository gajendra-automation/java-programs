package javaprograms;

import java.util.Arrays;

public class BinarySearch {
	public static void main(String[]args) {
		int[]a= {10,23,4,56,6,4};
		Arrays.sort(a);
		int count=0;
		int key=10;
		int low=0;
		int hig=a.length-1;
		while(low<=hig) {
			int mid=(low+hig)/2;
			if(key==a[mid]) {
				count++;
				break;
			}else if(key>a[mid]) {
				low=mid+1;
			}else
				hig=mid-1;
		}
		if(count==1) {
			System.out.println("Key Found");
		}else {
			System.out.println("Key not Found");
		}
	}
}
