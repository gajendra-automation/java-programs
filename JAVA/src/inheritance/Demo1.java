package inheritance;

public class Demo1 extends Demo{
	Demo1(){
		System.out.println("From no argument Constructor");
	}
	Demo1(int a){
		System.out.println("From parameterised Constructor of Demo1");
	}
	{
		System.out.println("From NSIB2");
	}
}
