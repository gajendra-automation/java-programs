package constructor;

public class P2 extends P1 {
	public void print() {
		System.out.println(a);
	}
	public static void main(String[] args) {
		System.out.println("From p2");
		P2 obj=new P2();
		obj.print();
	}
}
