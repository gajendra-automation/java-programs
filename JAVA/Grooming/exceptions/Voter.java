package exceptions;

public class Voter {
	String name;
	int age;
	Voter(){}
	Voter(String name, int age){
		this.name=name;
		if(age>=18) {
		this.age=age;
		}else {
		throw new AgeException();
		}
	}
	@Override
	public String toString() {
		return "Voter [name=" + name + ", age=" + age + "]";
	}
	
}
