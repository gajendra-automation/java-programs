package arrays;
public class VarArgsMethod{
	public static void add(int...a) {
		int sum=0;
		for(int i=0;i<a.length;i++) {
			sum=sum+a[i];
		}
		System.out.println(sum);
	}
	public static void main(String[]args) {
		add(10,20);
		add(10,20,30);
		add(1,2,3,5,6);
	}   
}
