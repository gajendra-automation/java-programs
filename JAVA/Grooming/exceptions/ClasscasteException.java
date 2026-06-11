package exceptions;

public class ClasscasteException {
	public static void main(String[] args) {
		A obj=new A();
		B obj1=(B)obj;
		System.out.println(obj);
		System.out.println(obj1);
		
	}
}
