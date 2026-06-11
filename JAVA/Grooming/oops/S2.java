package oops;

public class S2 extends S1{
	int i=20;
	{
		int i=30;
		System.out.println(i);//30
		System.out.println(this.i);
		System.out.println(super.i);
	}
}
