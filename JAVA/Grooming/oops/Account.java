package oops;

public class Account {
	private String name;
	private double bal;
	private int acno;
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name=name;
	}
	public double getBal() {
		return bal;
	}
	public  void setBal(double bal) {
		this.bal=bal;
	}
	public int getAcno() {
		return acno;
	}
	public void setAcno(int acno) {
		this.acno=acno;
	}
	Account(){}
	
	public Account(String name, double bal, int acno) {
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
