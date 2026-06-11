package inheritance;

public class LoanAccount extends Account {
	double lamt;
	double lbal;
	LoanAccount(){
		
	}
	LoanAccount(int acno,String name,double bal,String ifsc,double lamt,double lbal){
		super(acno,name,bal,ifsc);
		this.lamt=lamt;
		this.lbal=lbal;	
	}
	
	public void display() {
		System.out.println("Account Deatials");
		System.out.println("Account Number :" +acno);
		System.out.println("Account holder name :" +name);
		System.out.println("Account balance :" +bal);
		System.out.println("ifsc code :" +ifsc);
		System.out.println("Loan amount :" +lamt);
		System.out.println("Laon balnce :" +lbal);
	}
	
}

