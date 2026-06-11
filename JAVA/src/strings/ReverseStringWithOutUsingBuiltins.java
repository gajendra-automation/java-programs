package strings;

public class ReverseStringWithOutUsingBuiltins {

	public static void main(String[] args) {
		int i=0;
		String s="level";
		boolean yes = false;
		while(s.length()/2>i) {
			if(s.charAt(i)!=s.charAt(s.length()-1-i)) {
				yes=false;
				i++;
			}else {
				yes=true;
			}
			if(yes==true)
				System.out.println("pallindrome");
			else
				System.out.println("not a pallindrome");
		}
	}
}
