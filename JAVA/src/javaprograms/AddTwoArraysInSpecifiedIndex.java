package javaprograms;

public class AddTwoArraysInSpecifiedIndex {
	public static void main(String[]args) {
		int[]a= {1,2,7,8,9,10};
		int []b= {3,4,5,6};
		int[]res=add(a,b,2);
		for (int i = 0; i < res.length; i++) {
			System.out.println(res[i]);
		}
	}
	public static int[] add(int[]x,int[]y,int index) {
		if(index<0 || index>x.length-1) {
			System.out.println("Index not in the range");
			return x;
		}
		int []z=new int[x.length+y.length];
		for(int i=0;i<y.length;i++) {
			
				z[index+i]=y[i];
			}
		for(int i=0;i<x.length;i++)
		{
			if(i<index)
				z[i]=x[i];
			else
				z[y.length+i]=x[i];
		}
		return z;
			
		}
	}

