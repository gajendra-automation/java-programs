package oops;

public class R3 {
	public static void main(String[]args) {
		R1 obj=new R1();
		obj.test();
		R2 obj2=new R2();
		obj2.test();
		R1 obj3=new R2();
		obj3.test();
	}
}
