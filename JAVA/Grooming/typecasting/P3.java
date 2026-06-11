package typecasting;

public class P3 {
	public static void main(String[]args) {
		A obj=new B();
		B obj1=(B)obj;
		System.out.println(obj1.a);
		System.out.println(obj1.b);
	}
}
