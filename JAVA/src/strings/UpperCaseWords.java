package strings;

import java.util.Scanner;

public class UpperCaseWords {
	 public static void main(String[]args) {
			/*
			 * Scanner sc=new Scanner(System.in); System.out.println("Enter the word");
			 * String s=sc.next();
			 */
		 String s="gajendra";
		 String res=upper(s);
		 System.out.println(res);
	 }
	 public static String upper(String s) {
		 char[]ch=s.toCharArray();
		 for(int i=0;i<ch.length;i++) {
			 if(ch[i]>='a' && ch[i]<='z') {
				 ch[i]=(char)(ch[i]-32);
			 }
		 }
		 String res=new String(ch);
		 return res;
	 }
}
