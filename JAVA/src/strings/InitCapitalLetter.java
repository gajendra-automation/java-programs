package strings;

import java.util.Scanner;

public class InitCapitalLetter {
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the name");
			String s=sc.nextLine();
			String res=initCap(s);
			System.out.println(res);
	}
	public static String initCap(String s) {
		char[] ch = s.toCharArray();
		for(int i=0;i<ch.length;i++) {
			if(i==0 &&ch[i]!=' '||ch[i-1]==' '&&ch[i]!=' ') {
				if(ch[i]>='a'&&ch[i]<='z') {
					ch[i]=(char)(ch[i]-32);
	}
			}else {
				if(ch[i]>='A' && ch[i]<='Z') {
					ch[i]=(char)(ch[i]+32);
				}
			}
		}
		String res=new String(ch);
		return res;
	}
}
