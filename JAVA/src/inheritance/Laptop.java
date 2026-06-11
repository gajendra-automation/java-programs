package inheritance;

public class Laptop implements Comparable{
     int lid;
     static int count;
     String brand;
     String processor;
     String ram;
     double price;
     Laptop(){
     }
	public Laptop(String brand, String processor, String ram, double price) {
		super();
		this.lid = lid;
		this.brand = brand;
		this.processor = processor;
		this.ram = ram;
		this.price = price;
	}
	{
		count++;
		lid=count;
	}
	@Override
	public String toString() {
		return "Laptop [lid=" + lid + ", brand=" + brand + ", processor=" + processor + ", ram=" + ram + ", price="
				+ price + "]";
	}
	public int compareTo(Object o) {
	Laptop temp=(Laptop)o;
	   if(this.price>temp.price)
	   {
		   return 1;
	   }
	   else if(this.price<temp.price) {
		   return-1;
	   }
	   else 
	   {
		   return 0;
	   }
	}

}