package basics;

public class PrintFirsTtEvenNumbers {
	 public static void main(String[] args) {
		 sum(10);
		 primeNum(5);
		int a=1;
		while(a<50) {
			if(a%2==0) {
				System.out.println(a);
			}
			a++;
		}
	}
	 public static void sum(int num) {
		 int sum=0;
		 while(num<100) {
			 if(num%2!=0) {
				 sum=sum+num;
			 }
			 num++;
		 }
		 System.out.println(sum);
	 }
	 public static void primeNum(int n) {
		 int i=2;
		 int count=0;
		 while(i>=n/2) {
			 if(n%2==0) {
				 count++;
				 break;
			 }
		 }
		 i++;
		 if(count==0) {
			 System.out.println("p");
		 }else {
			 System.out.println("np");
		 }
		 
	 }
}
