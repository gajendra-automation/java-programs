package oops;

public class L3 {
	//Example for variable shadowing
	public static void main(String[]args) {
		L1 obj=new L1();
		System.out.println(obj.a);
		L2 obj2=new L2();
		System.out.println(obj2.a);
		L1 obj3=new L2();
		System.out.println(obj3.a);
		
	}
}
