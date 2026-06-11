package arrays;

public class Occurance {
	public static void main(String[]args) {
		String s="NJNSZDFHBMKJSFntNNNNNNNNHMHMB";
		char c='N';
		char[]ch=s.toCharArray();
		int count=0;
		for(int i=0;i<ch.length;i++) {
			if(ch[i]==c) {
				count++;
			}
		}
		System.out.println(count);
	}
}
