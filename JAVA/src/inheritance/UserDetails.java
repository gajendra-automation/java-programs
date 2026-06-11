package inheritance;

public class UserDetails {

	int acno;
	String name;
	double bal;
	String IFSC;
  UserDetails(){
	  
  }
  UserDetails(int acno,String name, double bal,String IFSC){
	  this.acno=acno;
	  this.name=name;
	  this.bal=bal;
	  this.IFSC=IFSC;
  }
  public void userAccountDetails() {
	  System.out.println("User acccount numer is "+ acno);
	  System.out.println("Account holder name is "+ name);
	  System.out.println("Account balance is " +bal);
	  System.out.println("IFSC code is "+ IFSC);
  }
  public double deposit(double amt) {
	  if(amt>0) {
		  bal=amt;
		  System.out.println(amt + "Is successfully deposited to your account "+acno);
		  System.out.println("The updated balance is "+bal);
		  return bal;
	  }
	  else {
		  System.out.println(amt +"Is invalid amount please enter valid amount");
		  return bal;
	  }
  }
  public double withdraw(double amt) {
	  if(bal>=amt) {
		  bal=amt;
		  System.out.println(amt +"Is debited from your account "+acno);
		  System.out.println("Updated balance is"+ bal);
		  return bal;
	  }else {
		  System.out.println("Entered amount is invalid please check");
		  return bal;
	  }
  }
  
}
