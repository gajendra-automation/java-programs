package strings;


public class ReverseString {
	public static void main(String[] args) {
	String s="Gajendra";
	String s1="GAJENDRA";
	//By using tocharArray()
	char[]ch=s.toCharArray();
		for (int i=0;i<ch.length;i++) {
		System.out.println(ch[i]);
	}
		//By using charAt(int index)
		String s2="hello";
		String a="";
		for(int i=s.length()-1;i>=0;i--) {
			a=a+s.charAt(i);
		}
		System.out.println(a);
		//By using Length()
		System.out.println(a.length());
		//By using toUppercase()
		String s3=s.toUpperCase(); 
		System.out.println(s3);
		//By using to toLowercase()
		System.out.println(s3.toLowerCase());
		//Concate the two strings
		System.out.println(s.concat(s2));
		//By usng contains()
		System.out.println(s.contains(s2));
		//By using indexof()
		System.out.println(s.indexOf('j'));
		//By using substring()
		System.out.println(s.substring(0, 2));
		byte[]b=s.getBytes();
		for(int i=0;i<b.length;i++) {
			System.out.println(b[i]);
		}
		String[] s4 = s.split("");
		for (int i = 0; i < s4.length; i++) {
			System.out.println(s4[i]);
		}
		System.out.println(s.startsWith("G"));
		//By using endsWith()
		System.out.println(s.endsWith("S"));
		//By using trim()
		String s5=" Hello hi ";
		System.out.println(s5.trim());
		//By Using equals()
		System.out.println(s.equals(s2));
		//bY using equalsIgnoranceCase
		if(s1.equalsIgnoreCase(s)) {
			System.out.println("True");
		}
		
	}
}