
public class PallindromeString {
	
	public static void main(String[]args) {
		String st="VIKAVI";
		String rev="";
		for(int i=st.length()-1;i>=0;i--) {
			rev=rev+st.charAt(i);
		}
	if(rev.equals(st)) {
		System.out.println("Pallindrome");
	}else {
		System.out.println("Not Pallindrome");
	}
	}
}
