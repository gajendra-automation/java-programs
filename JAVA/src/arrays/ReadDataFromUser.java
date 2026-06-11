package arrays;

public class ReadDataFromUser {
	public static void main(String[] args) {
		System.out.println(args.length);
		for(int i=0;i<args.length;i++) {
			System.out.println(args[i]+":"+args[i].length());
		}
		/*
		 * We can read the data from the users in three ways i)By using scanner class
		 * ii)By using Hard coding 
		 * iii)By using command LineArgument
		 */
	}
}
