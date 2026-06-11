package constructor;

public class Demo {
Demo(){
	System.out.println("From Demo1");
}
{
	System.out.println("From NSIB1");
}
Demo(int a){
	this();
	System.out.println("paramterised Constructor of Demo1");
}
}
