package oops;

public class AcDriver {
	public static void main(String[] args) {
		Account a=new Account("Gajendra",5000,101);
		a.display();
		a.setAcno(102);
		a.display();
		System.out.println(a.getAcno());
	}
}