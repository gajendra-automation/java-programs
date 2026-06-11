package javaprograms;

public class InsertTheElementSpecifiedIndex {
	public static void main(String[] args) {
		int[]a= {1,5,4,5,54,8};
		int []res=insert(a,40,2);
		for(int i=0;i<res.length;i++) {
			System.out.println(res[i]);
		}
	}
	public static int[]insert(int[]x,int element,int index)
	{
		if(index<0 || index>x.length-1)
		{
			System.out.println("ArrayIndexOutOfBoundsException");
			return x;
		}
		int [] y=new int[x.length+1];
		y[index]=element;
		for(int i=0;i<x.length;i++)
		{
			if(i<index)
			{
				y[i]=x[i];
			}
			else
				y[i+1]=x[i];
		}
		return y;
	}
}