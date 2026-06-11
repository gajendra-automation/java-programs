package strings;

public class ReverseEachWord2 {
   public static void main(String[] args) {
	String s=" how are you iam fine";
	System.out.println(rev(s));
}
   public static String rev(String s) {
	   String[]str=s.split(" ");
	   String res="";
	   for(int i=0;i<str.length;i++) {
		   res+=rev(str[i]);
		   if(i!=str.length-1) {
			   
		   }
	   }
	   return res;
   }
}
