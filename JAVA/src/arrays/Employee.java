package arrays;

public class Employee {
	String eid;
	static int count=0;
	static String cname="QSP00";
	String name;
	private double sal;
	double getSal() {
		return sal;
	}
	void setSal(double sal) {
		this.sal=sal;
	}
	{
		count++;
		eid=cname+count;
	}
	Employee(String name,double sal){
		this.name=name;
		this.sal=sal;
	}
	public void display() {
		System.out.println("Employee Details :");
		System.out.println("Employee id " + eid);
		System.out.println("Employee Name " + name);
		System.out.println("Employee Salary " + sal);
		System.out.println("========================");
	}
}
