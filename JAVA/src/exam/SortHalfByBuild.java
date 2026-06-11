package exam;

import java.util.Arrays;

public class SortHalfByBuild {
	public static void main(String[] args) {
		int[]a= {110,20,50,365,675,95};
		Arrays.sort(a, 3, a.length);
		for (int i = 0; i < a.length; i++) {
			
			System.out.println(a[i]);
		}
	}

}
