package exam;

public class Emp {
	int eid;
	String name;
	double sal;
	Emp(){}
	Emp(int eid,String name,double sal){
		this.eid=eid;
		this.name=name;
		if(sal>0) {
			this.sal=sal;
		}else {
			throw new SalaryException();
		}
	}
	@Override
	public String toString() {
		return "Emp [eid=" + eid + ", name=" + name + ", sal=" + sal + "]";
	}
	
}
