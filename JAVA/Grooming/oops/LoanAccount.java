package oops;

public class LoanAccount extends Account1 {
	double emi;
	double lamt;
	LoanAccount(String name,double bal,int acno,double emi,double lamt){
		super(name,bal,acno);
		this.emi=emi;
		this.lamt=lamt;
	}
	public void display() {
		System.out.println("Account Details");
		System.out.println("Account holder name "+ name);
		System.out.println("Account balance "+ bal);
		System.out.println("Account number "+ acno);
		System.out.println("Loan amount" + lamt);
		System.out.println("Monthly installment "+ emi);
		System.out.println("=========================");
	}
}
