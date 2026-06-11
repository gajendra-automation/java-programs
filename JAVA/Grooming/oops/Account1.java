package oops;

public class Account1 {
	String name;
	double bal;
	int acno;
	public Account1(String name, double bal, int acno) {
		super();
		this.name = name;
		this.bal = bal;
		this.acno = acno;
	}
	public void display() {
		System.out.println("Account Details");
		System.out.println("Account holder name "+ name);
		System.out.println("Account balance "+ bal);
		System.out.println("Account number "+ acno);
		System.out.println("=========================");
	}
}
