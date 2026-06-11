package oops;

public class T3 {
	public static void main(String[]args) {
		T1 obj=new T1();
		obj.test();
		T2 obj2=new T2();
		obj2.test();
		T1 obj3=new T2();
		obj3.test();
	}
}
