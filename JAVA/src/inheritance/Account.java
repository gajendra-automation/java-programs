package inheritance;

public class Account {
	int acno;
	String name;
	double bal;
	String ifsc;
	
	Account(){
		
	}
	Account(int acno,String name,double bal,String ifsc){
		this.acno=acno;
		this.name=name;
		this.bal=bal;
		this.ifsc=ifsc;
	}
	public void display() {
		System.out.println("Account Deatials");
		System.out.println("Account Number :" +acno);
		System.out.println("Account holder name :" +name);
		System.out.println("Account balance :" +bal);
		System.out.println("ifsc code :" +ifsc);  
	}
	public double deposit(double amt) {
		if(amt>0) {
			bal=amt;
			System.out.println(amt+" is Successfully credited to your account " +acno);
			System.out.println("The updated balance is "+bal);
			return bal;
		}else {
			System.out.println(amt+" Invalid balance please check ");
			return bal;
		}
		
	}
	public double withdraw(double amt) {
		if(bal>=amt) {
			bal=amt;
			System.out.println(amt +" is debited from your account " +acno);
			System.out.println("The updated balance is " +bal);
			return bal;
		}else {
			System.out.println("Invalid Balance.....!please check once");
			return bal;
		}
		
		
	}
}




