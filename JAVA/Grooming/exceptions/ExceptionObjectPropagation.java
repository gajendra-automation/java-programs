package exceptions;

public class ExceptionObjectPropagation {
	public static void main(String[] args) {
		System.out.println("main Begin");
		romeo();
		System.out.println("Main end");
	}
	public static void romeo() {
		System.out.println("romeo begin");
		juliet();
		System.out.println("romeo end");
	}
	public static void juliet() {
		System.out.println("juliet begins");
		int a=10;
		int b=0;
		int c=a/b;
		System.out.println(c);
		System.out.println("juliet end");
	}
}
