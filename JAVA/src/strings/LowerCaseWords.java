package strings;

import java.util.Scanner;

public class LowerCaseWords {
	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the words");
	String s=sc.nextLine();
	String l=lower(s);
	System.out.println(l);
}
	public static String lower(String s) {
		char[]ch=s.toCharArray();
		for(int i=0;i<ch.length;i++) {
			if(ch[i]>='A' && ch[i]<='Z' ) {
				ch[i]=(char)(ch[i]+32);
			}
		}
		String res=new String(ch);
		return res;
	}
}
