package patterns;

public class A2 {
	public static void main(String[] args) {
		int n=5;
		for(int i=1;i<n;i++) {
			char ch='a';
			int a=1;
			for (int j =1; j <n; j++) {
				if(i==1||i==3) {
				System.out.print(ch++);
				}else {
					System.out.print(a++);
				}
			
			}
	
			
			System.out.println();
		}
	}
}
								
			
