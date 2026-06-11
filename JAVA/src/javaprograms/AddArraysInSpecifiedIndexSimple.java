package javaprograms;

public class AddArraysInSpecifiedIndexSimple {
	public static void main(String[] args) {
		int[]a= {1,2,7,8,9,10};
		int[]b= {3,4,5,6};
		int index=2 ;
		int[]c=new int[a.length+b.length];
		for(int i=0;i<b.length;i++) {
			if(index<0 || index>=a.length) {
				System.out.println("Index is not in the range");
			}
			  c[index+i]=b[i];
           }
		for(int i=0;i<a.length;i++) {
			if(i<index) {
				c[i]=a[i];
			}else
				c[b.length+i]=a[i];
		}
		for(int i=0;i<c.length;i++) {
			System.out.println(c[i]);
		}
	}
}
