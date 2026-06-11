package oops;

public class P9 extends P8{
	public void test() {
		System.out.println("From concrete class p9");
	}
	public static void main(String[]args) {
		P8 obj=new P9();
		obj.test();
		obj.print();
	}
}
