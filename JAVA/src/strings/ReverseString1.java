package strings;

public class ReverseString1 {

	public static void main(String[] args) {
		String s= "Gajendra";
		String s1="";
		char[]ch=s.toCharArray();
		for(int i=s.length()-1;i>=0;i--) {
			s1+=ch[i];
		}
       System.out.println(s1);
	}

}
