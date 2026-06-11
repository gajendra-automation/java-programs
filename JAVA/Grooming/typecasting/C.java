package typecasting;

public class C {
	public static void main(String[]args) {
		B obj=new B();
		System.out.println(obj.a);
		System.out.println(obj.b);
		A obj1=obj;
		System.out.println(obj1.a);
		//System.out.println(obj1.b);
	}
}
