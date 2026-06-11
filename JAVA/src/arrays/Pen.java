package arrays;

public class Pen implements Comparable {
	int pid;
	String name;
	double price;
	
	Pen(){
	}
	Pen(int pid,String name,double price){
		this.pid=pid;
		this.name=name;
		this.price=price;
	}
	@Override
	public String toString() {
		return "Pen [pid=" + pid + ", name=" + name + ", price=" + price + "]";
	}
	public int compareTo(Object o) {
		Pen p1=(Pen)o;
		return this.name.compareTo(p1.name);
	}
}
