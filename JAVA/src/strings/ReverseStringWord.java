package strings;

public class ReverseStringWord {
	public static void main(String[] args) {
		String s="hello";
		char[]ch=s.toCharArray();
		String s1="";
		for(int i=0;i<ch.length;i++) {
			s1=ch[i]+s1;
		}
		System.out.println(s1);
	}
}
