package basics;

public class CheckCharacter {
	public static void main(String[] args) {
		/**
		 * this is used to find the given character is special character or not
		 */
		char ch='A';
		if(ch>='a'&& ch<='b'||ch>='A'&&ch<='Z'||ch>='0'&&ch<='9') {
			System.out.println(ch +" is not a special character");
		}else {
			System.out.println(ch + " is a special character");
		}
	}
}
