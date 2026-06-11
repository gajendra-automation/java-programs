package constructor;

public class Person {
 String name;
 int age;
 public Person(String personName, int personAge) {
	 name =personName;
	 age = personAge;
 }
 
 void display() {
	 System.out.println(name);
	 System.out.println(age);
 }
 
 public static void main(String[]args) {
	 Person p1=new Person("Dava Gajendra", 25);
	 p1.display();
 }
}
