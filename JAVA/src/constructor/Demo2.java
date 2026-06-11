package constructor;

public class Demo2 extends Demo {
Demo2(){
	System.out.println("From Demo2");
}
{
	System.out.println("NSI2");
}
Demo2(int a){
	this();
	System.out.println("From paramterised Constructor");
}
}
