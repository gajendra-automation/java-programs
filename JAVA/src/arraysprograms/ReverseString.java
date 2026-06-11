package arraysprograms;

public class ReverseString {
	public static void main(String[]args) {
		String st="Dava Gajendra";
		String rev="";
		char []ch=st.toCharArray();
		for(int i=0;i<ch.length;i++) {
			rev=ch[i]+rev;
		}
		System.out.println(rev);
		
	}
}
