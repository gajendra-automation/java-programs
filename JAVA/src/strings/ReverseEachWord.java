package strings;

public class ReverseEachWord {
   public static void main(String[]args) {
	   String s="gajendra";
	   System.out.println(upper(s));
	   String s1="GAJENDRA SFDHF KJHKJ KJHJJK";
	   System.out.println(lower(s1));
	   String s2="gajendra hd hello how are you";
	   System.out.println(initCap(s2));
	   String s3="gajendra how are you";
	   System.out.println(initCapFirst(s3));
   }
	   public static String upper(String s) {
	   char []ch=s.toCharArray();
	   for(int i=0;i<ch.length;i++) {
		   if(ch[i]>='a' && ch[i]<='z') {
			   ch[i]=(char)(ch[i]-32);
		   }
	   }
	   
	   String str=new String(ch);
	   return str;
}
	   public static String lower(String a) {
		   char[]ch=a.toCharArray();
		   for(int i=0;i<ch.length;i++) {
			  
			   if(ch[i]>='A' && ch[i]<='Z') {
				   ch[i]=(char)(ch[i]+32);
			   }
			   
		   }
		   String str1=new String(ch);
		   return str1;
	   }
	   
	   public static String initCap(String s) {
		   char[] ch=s.toCharArray();
		   for(int i=0;i<ch.length;i++) {
			   if(i==0 && ch[i]!=' ' || ch[i-1]==' ' && ch[i]!=' ') {
				   if(ch[i]>='a' && ch[i]<='z') {
					   ch[i]=(char)(ch[i]-32);
				   }
			   }
			   else {
				   if(ch[i]>='A'&& ch[i]<='Z') {
					   ch[i]=(char)(ch[i]+32);
				   }
			   }
		   }
		   String str =new String(ch);
		   return str;
	   }
	   
	   public static String initCapFirst(String s) {
		   char[] ch=s.toCharArray();
		   for(int i=0;i<ch.length;i++) {
			   if(i==0 && ch[i]!=' ') {
				   if(ch[i]>='a' && ch[i]<='z') {
					   ch[i]=(char)(ch[i]-32);
				   }
			   }
			   
		   }
		   String str =new String(ch);
		   return str;
	   }
}