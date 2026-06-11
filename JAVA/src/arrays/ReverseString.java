package arrays;

public class ReverseString {
	public static void main(String[]args) {
		String s="Gajendra";
		String s1="";
		char[]ch=s.toCharArray();
		for(int i=0;i<ch.length;i++) {
			s1=ch[i]+s1;
		}
		System.out.println(s1);
	}
}
