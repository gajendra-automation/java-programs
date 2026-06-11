package oops;

public class Emp {
	static int count=0;
	String ename;
	double sal;
	int eid;
	Emp(){
	}
	Emp(String ename,double sal){
		this.ename=ename;
		this.sal=sal;
	}
	{
		eid=count;
		count++;
	}
	public void display() {
		System.out.println("Emp Details");
		System.out.println("Employee name "+ ename);
		System.out.println("Employee salary "+ sal);
		System.out.println("Employee id "+ eid);
	}
	
}
