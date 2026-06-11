package exam;

public class AddElementsInSpecifiedIndex {
	public static void main(String[]args) {
		int[]a= {10,20,40,50,60};
		int[]res=insert(a,30,2);
		for(int i=0;i<res.length;i++) {
			System.out.println(res[i]);
		}
	}
	public static int[]insert(int[]x,int ele,int index){
		if(index<0 ||index>x.length-1) {
			System.out.println("Index out of bounds");
			return x;
		}
		int[]y=new int[x.length+1];
		y[index]=ele;
		for(int i=0;i<x.length;i++) {
			if(i<index) {
				y[i]=x[i];
			}else
				y[i+1]=x[i];
				
		}
		return y;
	}
}
